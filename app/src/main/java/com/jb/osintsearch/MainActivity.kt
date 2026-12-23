package com.jb.osintsearch

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.jb.osintsearch.databinding.ActivityMainBinding
import com.jb.osintsearch.export.HtmlExporter
import com.jb.osintsearch.export.PdfExporter
import com.jb.osintsearch.model.SearchReport
import com.jb.osintsearch.ui.ResultAdapter
import kotlinx.coroutines.launch

/** Главный экран приложения. */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: com.jb.osintsearch.ui.SearchViewModel by viewModels()
    private lateinit var adapter: ResultAdapter

    private var lastEntities = emptyList<com.jb.osintsearch.model.DetectedEntity>()
    private var lastResults = emptyList<com.jb.osintsearch.model.SearchResultItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ResultAdapter { item ->
            // Открытие ссылки во внешнем браузере.
            runCatching {
                startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse(item.url)))
            }.onFailure {
                Toast.makeText(this, "Нет браузера для ссылки", Toast.LENGTH_SHORT).show()
            }
        }
        binding.rvResults.layoutManager = LinearLayoutManager(this)
        binding.rvResults.adapter = adapter

        binding.btnSearch.setOnClickListener { doSearch() }
        binding.btnHtml.setOnClickListener { exportHtml() }
        binding.btnPdf.setOnClickListener { exportPdf() }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { st ->
                    binding.progress.visibility = if (st.loading) View.VISIBLE else View.GONE
                    lastEntities = st.entities
                    lastResults = st.results
                    adapter.submit(st.results)
                    st.error?.let {
                        Toast.makeText(this@MainActivity, it, Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    private fun doSearch() {
        val text = binding.etInput.text?.toString().orEmpty()
        if (text.isBlank()) {
            Toast.makeText(this, "Введите текст или данные для поиска", Toast.LENGTH_SHORT).show()
            return
        }
        viewModel.search(text)
    }

    private fun currentReport() = SearchReport(
        input = binding.etInput.text?.toString().orEmpty(),
        entities = lastEntities,
        results = lastResults
    )

    private fun exportHtml() {
        runCatching {
            val file = HtmlExporter(this).export(currentReport())
            HtmlExporter(this).share(file)
        }.onFailure { e ->
            Toast.makeText(this, "Ошибка экспорта HTML: ${e.localizedMessage ?: e.javaClass.simpleName}", Toast.LENGTH_LONG).show()
        }
    }

    private fun exportPdf() {
        runCatching {
            val file = PdfExporter(this).export(currentReport())
            PdfExporter(this).share(file)
        }.onFailure { e ->
            Toast.makeText(this, "Ошибка экспорта PDF: ${e.localizedMessage ?: e.javaClass.simpleName}", Toast.LENGTH_LONG).show()
        }
    }
}