package com.uteq.revistas.ui

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.uteq.revistas.api.ApiError
import com.uteq.revistas.databinding.ActivityListBinding

/** Pantalla base: carga, lista, vacío y error con reintento (sin duplicar código). */
abstract class BaseListActivity : AppCompatActivity() {
    protected lateinit var b: ActivityListBinding
    abstract val screenTitle: String
    abstract fun load()
    open fun canGoBack() = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityListBinding.inflate(layoutInflater)
        setContentView(b.root)
        setSupportActionBar(b.toolbar)
        supportActionBar?.title = screenTitle
        supportActionBar?.setDisplayHomeAsUpEnabled(canGoBack())
        b.recycler.layoutManager = LinearLayoutManager(this)
        b.btnRetry.setOnClickListener { load() }
        load()
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }

    protected fun showLoading() {
        b.progress.visibility = View.VISIBLE
        b.messageBox.visibility = View.GONE
        b.recycler.visibility = View.GONE
    }

    protected fun showList(adapter: RecyclerView.Adapter<*>) {
        b.progress.visibility = View.GONE
        b.messageBox.visibility = View.GONE
        b.recycler.visibility = View.VISIBLE
        b.recycler.adapter = adapter
    }

    protected fun showEmpty() = showMessage("No se encontraron resultados.", false)

    protected fun showError(e: ApiError) = showMessage(
        when (e) {
            ApiError.NO_CONNECTION -> "Sin conexión a Internet."
            ApiError.TIMEOUT -> "El servidor tardó demasiado en responder."
            ApiError.PARSE -> "Los datos recibidos no tienen el formato esperado."
            ApiError.SERVER -> "Error al consultar el servidor."
        }, true
    )

    private fun showMessage(text: String, retry: Boolean) {
        b.progress.visibility = View.GONE
        b.recycler.visibility = View.GONE
        b.messageBox.visibility = View.VISIBLE
        b.message.text = text
        b.btnRetry.visibility = if (retry) View.VISIBLE else View.GONE
    }
}
