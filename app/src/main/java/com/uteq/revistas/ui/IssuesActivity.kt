package com.uteq.revistas.ui

import android.content.Intent
import com.uteq.revistas.adapter.IssueAdapter
import com.uteq.revistas.api.ApiClient
import com.uteq.revistas.api.objects
import com.uteq.revistas.model.Issue

class IssuesActivity : BaseListActivity() {
    companion object {
        const val EXTRA_JOURNAL_ID = "journal_id"
        const val EXTRA_JOURNAL_NAME = "journal_name"
    }

    override val screenTitle get() = intent.getStringExtra(EXTRA_JOURNAL_NAME) ?: "Ediciones"

    override fun load() {
        val journalId = intent.getStringExtra(EXTRA_JOURNAL_ID) ?: return finish()
        showLoading()
        ApiClient.get(this, "issues.php", mapOf("j_id" to journalId),
            onSuccess = { arr ->
                val list = arr.objects().map { Issue.from(it) }
                if (list.isEmpty()) showEmpty()
                else showList(IssueAdapter(list) { i ->
                    startActivity(
                        Intent(this, ArticlesActivity::class.java)
                            .putExtra(ArticlesActivity.EXTRA_ISSUE_ID, i.id)
                            .putExtra(ArticlesActivity.EXTRA_TITLE, i.title.ifEmpty { "Vol. ${i.volume} Núm. ${i.number}" })
                    )
                })
            },
            onError = { showError(it) })
    }
}
