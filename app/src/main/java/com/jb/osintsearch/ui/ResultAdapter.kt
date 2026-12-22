package com.jb.osintsearch.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.jb.osintsearch.R
import com.jb.osintsearch.model.SearchResultItem

/** Адаптер списка результатов поиска. */
class ResultAdapter(
    private val onClick: (SearchResultItem) -> Unit
) : RecyclerView.Adapter<ResultAdapter.VH>() {

    private val items = mutableListOf<SearchResultItem>()

    fun submit(list: List<SearchResultItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val icon: ImageView = view.findViewById(R.id.ivIcon)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val source: TextView = view.findViewById(R.id.tvSource)
        val snippet: TextView = view.findViewById(R.id.tvSnippet)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_result, parent, false)
        return VH(v)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.icon.setImageResource(R.drawable.ic_face_scan)
        holder.title.text = item.title
        holder.source.text = item.source
        holder.snippet.text = item.snippet
        holder.itemView.setOnClickListener { onClick(item) }
    }
}