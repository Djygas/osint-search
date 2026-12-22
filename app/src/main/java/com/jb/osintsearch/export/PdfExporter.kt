package com.jb.osintsearch.export

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.itextpdf.kernel.colors.ColorConstants
import com.itextpdf.kernel.colors.DeviceRgb
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Cell
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.element.Table
import com.itextpdf.layout.properties.TextAlignment
import com.jb.osintsearch.model.SearchReport
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Экспорт отчёта в PDF (iText7, таблицы, статистика). */
class PdfExporter(private val context: Context) {

    fun export(report: SearchReport): File {
        val file = File(context.cacheDir, "osint_report_${System.currentTimeMillis()}.pdf")
        val pdf = PdfDocument(PdfWriter(file.absolutePath))
        val doc = Document(pdf)

        doc.add(Paragraph("OSINT Search — Отчёт")
            .setFontSize(20f)
            .setFontColor(DeviceRgb(0x1E, 0x88, 0xE5)))

        val df = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale("ru"))
        doc.add(Paragraph("Дата: ${df.format(Date(report.timestamp))}")
            .setFontSize(10f).setFontColor(ColorConstants.GRAY))

        doc.add(Paragraph("Обнаруженные сущности").setFontSize(14f).setBold())
        val t1 = Table(floatArrayOf(2f, 4f, 1.5f))
        t1.addCell(headerCell("Тип")).addCell(headerCell("Значение")).addCell(headerCell("Уверенность"))
        report.entities.forEach { e ->
            t1.addCell(Cell().add(Paragraph(e.type.title)))
                .addCell(Cell().add(Paragraph(e.value)))
                .addCell(Cell().add(Paragraph("${(e.confidence * 100).toInt()}%")))
        }
        doc.add(t1)

        doc.add(Paragraph("Результаты поиска").setFontSize(14f).setBold())
        val t2 = Table(floatArrayOf(3f, 2f, 2f, 3f))
        t2.addCell(headerCell("Заголовок")).addCell(headerCell("Источник"))
            .addCell(headerCell("Категория")).addCell(headerCell("Ссылка"))
        report.results.forEach { r ->
            t2.addCell(Cell().add(Paragraph(r.title)))
                .addCell(Cell().add(Paragraph(r.source)))
                .addCell(Cell().add(Paragraph(r.category)))
                .addCell(Cell().add(Paragraph(r.url).setFontSize(8f)))
        }
        doc.add(t2)

        doc.add(Paragraph("Статистика").setFontSize(14f).setBold())
        doc.add(Paragraph("Сущностей: ${report.entities.size}; результатов: ${report.results.size}"))

        doc.close()
        return file
    }

    private fun headerCell(text: String) =
        Cell().add(Paragraph(text).setBold().setFontColor(ColorConstants.WHITE))
            .setBackgroundColor(DeviceRgb(0x1E, 0x88, 0xE5))
            .setTextAlignment(TextAlignment.LEFT)

    fun share(file: File) {
        val uri = FileProvider.getUriForFile(
            context, context.packageName + ".fileprovider", file
        )
        context.startActivity(
            Intent.createChooser(
                Intent(Intent.ACTION_SEND).apply {
                    type = "application/pdf"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                },
                "PDF-отчёт OSINT"
            )
        )
    }
}