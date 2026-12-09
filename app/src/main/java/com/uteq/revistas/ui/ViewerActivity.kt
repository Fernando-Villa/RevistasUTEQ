package com.uteq.revistas.ui

import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.uteq.revistas.utils.Links

class ViewerActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_URL = "url"
        const val EXTRA_TITLE = "title"
    }

    private var web: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = intent.getStringExtra(EXTRA_TITLE)
        val url = intent.getStringExtra(EXTRA_URL).orEmpty()
        if (!Links.isSafe(url)) { finish(); return }

        val w = WebView(this)
        w.settings.javaScriptEnabled = false
        w.settings.allowFileAccess = false
        w.settings.allowContentAccess = false
        w.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(v: WebView, r: WebResourceRequest) =
                !Links.isSafe(r.url.toString())
        }
        web = w
        setContentView(w)
        w.loadUrl(url)
    }

    override fun onDestroy() {
        web?.let { it.stopLoading(); it.destroy() }
        super.onDestroy()
    }
}
