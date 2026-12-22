package com.jb.osintsearch.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.jb.osintsearch.R
import com.jb.osintsearch.model.FaceResultItem

/** Адаптер результатов поиска по лицу. */
class FaceResultAdapter(
    private val onClick: (FaceResultItem) -> Unit
) : RecyclerView.Adapter<FaceResultAdapter.VH>() {

    private val items = mutableListOf<FaceResultItem>()

    fun submit(list: List<FaceResultItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val avatar: ImageView = view.findViewById(R.id.ivAvatar)
        val name: TextView = view.findViewById(R.id.tvName)
        val similarity: TextView = view.findViewById(R.id.tvSimilarity)
        val source: TextView = view.findViewById(R.id.tvSource)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_face_result, parent, false)
        return VH(v)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.avatar.setImageResource(R.drawable.ic_face_scan)
        holder.name.text = item.name
        holder.similarity.text = "${(item.similarity * 100).toInt()}%"
        holder.source.text = item.source
        holder.itemView.setOnClickListener { onClick(item) }
    }
}