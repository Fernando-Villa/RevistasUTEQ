package com.uteq.revistas.ui

import android.content.Intent
import com.uteq.revistas.adapter.JournalAdapter
import com.uteq.revistas.api.ApiClient
import com.uteq.revistas.api.objects
import com.uteq.revistas.model.Journal

class JournalsActivity : BaseListActivity() {
    override val screenTitle = "Revistas UTEQ"
    override fun canGoBack() = false

    override fun load() {
        showLoading()
        ApiClient.get(this, "journals.php",
            onSuccess = { arr ->
                val list = arr.objects().map { Journal.from(it) }
                if (list.isEmpty()) showEmpty()
                else showList(JournalAdapter(list) { j ->
                    startActivity(
                        Intent(this, IssuesActivity::class.java)
                            .putExtra(IssuesActivity.EXTRA_JOURNAL_ID, j.id)
                            .putExtra(IssuesActivity.EXTRA_JOURNAL_NAME, j.name)
                    )
                })
            },
            onError = { showError(it) })
    }
}
