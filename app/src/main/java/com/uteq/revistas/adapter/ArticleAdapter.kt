package com.uteq.revistas.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.uteq.revistas.databinding.ItemArticleBinding
import com.uteq.revistas.model.Article

class ArticleAdapter(
    private val items: List<Article>,
    private val onAbstract: (Article) -> Unit,
    private val onHtml: (Article) -> Unit,
    private val onPdf: (Article) -> Unit
) : RecyclerView.Adapter<ArticleAdapter.VH>() {

    class VH(val b: ItemArticleBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemArticleBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val a = items[pos]
        h.b.tvTitle.text = a.title
        h.b.tvSection.text = a.section.ifBlank { "Investigación" }
        h.b.tvAuthors.text = if (a.authors.isBlank()) "Autores UTEQ" else "Autores: ${a.authors}"
        h.b.tvDate.text = if (a.date.isBlank()) "Publicación reciente" else "Publicado el: ${a.date}"

        if (a.doi.isBlank()) {
            h.b.tvDoi.text = "DOI no disponible"
            h.b.tvDoi.setOnClickListener(null)
        } else {
            h.b.tvDoi.text = "DOI: ${a.doi}"
            h.b.tvDoi.setOnClickListener {
                val url = if (a.doi.startsWith("http", true)) a.doi else "https://doi.org/${a.doi}"
                it.context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            }
        }

        // Cada formato se habilita solo si el servicio lo entrega
        h.b.btnAbstract.isEnabled = a.abstract.isNotBlank()
        h.b.btnHtml.isEnabled = a.htmlUrl.isNotBlank()
        h.b.btnPdf.isEnabled = a.pdfUrl.isNotBlank()
        h.b.btnAbstract.setOnClickListener { onAbstract(a) }
        h.b.btnHtml.setOnClickListener { onHtml(a) }
        h.b.btnPdf.setOnClickListener { onPdf(a) }
    }
}
