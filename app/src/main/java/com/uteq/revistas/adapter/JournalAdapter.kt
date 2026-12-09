package com.uteq.revistas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.uteq.revistas.databinding.ItemJournalBinding
import com.uteq.revistas.model.Journal

class JournalAdapter(
    private val items: List<Journal>,
    private val onClick: (Journal) -> Unit
) : RecyclerView.Adapter<JournalAdapter.VH>() {

    class VH(val b: ItemJournalBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemJournalBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val j = items[pos]
        h.b.tvName.text = j.name
        h.b.tvAcronym.text = j.acronym
        h.b.tvDesc.text = HtmlCompat.fromHtml(j.description, HtmlCompat.FROM_HTML_MODE_COMPACT)
        Glide.with(h.b.imgCover).load(j.cover.ifEmpty { null })
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(h.b.imgCover)
        h.itemView.setOnClickListener { onClick(j) }
    }
}
