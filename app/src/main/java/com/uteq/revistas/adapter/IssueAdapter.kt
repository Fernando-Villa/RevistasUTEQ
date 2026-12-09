package com.uteq.revistas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.uteq.revistas.databinding.ItemIssueBinding
import com.uteq.revistas.model.Issue

class IssueAdapter(
    private val items: List<Issue>,
    private val onClick: (Issue) -> Unit
) : RecyclerView.Adapter<IssueAdapter.VH>() {

    class VH(val b: ItemIssueBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemIssueBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val i = items[pos]
        h.b.tvTitle.text = i.title.ifBlank { "Vol. ${i.volume}  Núm. ${i.number}  (${i.year})" }
        h.b.tvDate.text = "Vol. ${i.volume} · Núm. ${i.number} · ${i.year}\n" +
                "Publicado: ${i.date.ifBlank { "sin fecha" }}"
        h.itemView.setOnClickListener { onClick(i) }
    }
}
