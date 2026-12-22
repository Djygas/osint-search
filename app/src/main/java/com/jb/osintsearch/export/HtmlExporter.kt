package com.jb.osintsearch.export

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.jb.osintsearch.model.SearchReport
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Экспорт отчёта в HTML (тёмная тема, таблицы, адаптивная вёрстка). */
class HtmlExporter(private val context: Context) {

    fun export(report: SearchReport): File {
        val df = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale("ru"))
        val sb = StringBuilder()
        sb.append("""<!DOCTYPE html><html lang="ru"><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>OSINT Отчёт</title>
<style>
body{background:#121212;color:#e0e0e0;font-family:Roboto,Arial,sans-serif;margin:16px}
h1{color:#4fc3f7;font-size:22px}h2{color:#81d4fa;font-size:18px;margin-top:24px}
table{width:100%;border-collapse:collapse;margin-top:8px;font-size:14px}
th,td{border:1px solid #333;padding:8px;text-align:left;vertical-align:top}
th{background:#1e1e1e;color:#4fc3f7}
tr:nth-child(even){background:#1a1a1a}
a{color:#4fc3f7;word-break:break-all}
.chip{display:inline-block;background:#1e88e5;color:#fff;border-radius:12px;padding:2px 10px;font-size:12px;margin:2px}
.meta{color:#9e9e9e;font-size:13px}
</style></head><body>""")
        sb.append("<h1>OSINT Search — Отчёт</h1>")
        sb.append("<p class='meta'>Дата: ${df.format(Date(report.timestamp))}</p>")

        sb.append("<h2>Обнаруженные сущности</h2><table><tr><th>Тип</th><th>Значение</th><th>Уверенность</th></tr>")
        report.entities.forEach { e ->
            sb.append("<tr><td><span class='chip'>${e.type.title}</span></td>")
                .append("<td>${e.value}</td><td>${(e.confidence * 100).toInt()}%</td></tr>")
        }
        sb.append("</table>")

        sb.append("<h2>Результаты поиска</h2><table><tr><th>Заголовок</th><th>Источник</th><th>Категория</th><th>Ссылка</th></tr>")
        report.results.forEach { r ->
            val link = if (r.url.isNotBlank()) "<a href='${r.url}'>${r.url}</a>" else "—"
            sb.append("<tr><td>${r.title}</td><td>${r.source}</td><td>${r.category}</td><td>$link</td></tr>")
        }
        sb.append("</table>")

        if (report.faceResults.isNotEmpty()) {
            sb.append("<h2>Поиск по лицу</h2><table><tr><th>Имя</th><th>Совпадение</th><th>Источник</th></tr>")
            report.faceResults.forEach { f ->
                sb.append("<tr><td>${f.name}</td><td>${(f.similarity * 100).toInt()}%</td><td>${f.source}</td></tr>")
            }
            sb.append("</table>")
        }

        sb.append("</body></html>")

        val file = File(context.cacheDir, "osint_report_${System.currentTimeMillis()}.html")
        file.writeText(sb.toString())
        return file
    }

    fun share(file: File) {
        val uri = FileProvider.getUriForFile(
            context, context.packageName + ".fileprovider", file
        )
        context.startActivity(
            Intent.createChooser(
                Intent(Intent.ACTION_SEND).apply {
                    type = "text/html"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                },
                "Отчёт OSINT"
            )
        )
    }
}