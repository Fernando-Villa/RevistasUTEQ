package com.uteq.revistas.ui

import android.content.Intent
import androidx.core.text.HtmlCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.uteq.revistas.adapter.ArticleAdapter
import com.uteq.revistas.api.ApiClient
import com.uteq.revistas.api.objects
import com.uteq.revistas.model.Article
import com.uteq.revistas.utils.Links

class ArticlesActivity : BaseListActivity() {
    companion object {
        const val EXTRA_ISSUE_ID = "issue_id"
        const val EXTRA_TITLE = "title"
    }

    override val screenTitle get() = intent.getStringExtra(EXTRA_TITLE) ?: "Artículos"

    override fun load() {
        val issueId = intent.getStringExtra(EXTRA_ISSUE_ID) ?: return finish()
        showLoading()
        ApiClient.get(this, "pubs.php", mapOf("i_id" to issueId),
            onSuccess = { arr ->
                val list = arr.objects().map { Article.from(it) }
                if (list.isEmpty()) showEmpty()
                else showList(ArticleAdapter(list, ::showAbstract, ::openHtml, ::downloadPdf))
            },
            onError = { showError(it) })
    }

    private fun showAbstract(a: Article) {
        MaterialAlertDialogBuilder(this)
            .setTitle(a.title)
            .setMessage(HtmlCompat.fromHtml(a.abstract, HtmlCompat.FROM_HTML_MODE_LEGACY))
            .setPositiveButton("Cerrar", null)
            .show()
    }

    private fun openHtml(a: Article) {
        startActivity(
            Intent(this, ViewerActivity::class.java)
                .putExtra(ViewerActivity.EXTRA_URL, a.htmlUrl)
                .putExtra(ViewerActivity.EXTRA_TITLE, a.title)
        )
    }

    private fun downloadPdf(a: Article) = Links.downloadPdf(this, a.pdfUrl, a.title)
}
