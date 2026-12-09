package com.uteq.revistas.utils

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.widget.Toast

object Links {
    /** Solo se permiten enlaces https del dominio de revistas UTEQ. */
    fun isSafe(url: String): Boolean = runCatching {
        val u = Uri.parse(url)
        u.scheme.equals("https", true) && u.host.equals("revistas.uteq.edu.ec", true)
    }.getOrDefault(false)

    /** La URL "view" abre el visor; "download" entrega el PDF directamente. */
    fun downloadPdf(ctx: Context, viewUrl: String, title: String) {
        if (!isSafe(viewUrl)) {
            Toast.makeText(ctx, "Enlace PDF no válido", Toast.LENGTH_SHORT).show()
            return
        }
        val url = viewUrl.replace("/article/view/", "/article/download/")
        val name = title.replace(Regex("[^A-Za-z0-9]+"), "_").trim('_').take(40)
            .ifEmpty { "articulo" } + "_${System.currentTimeMillis() % 100000}.pdf"
        try {
            val req = DownloadManager.Request(Uri.parse(url))
                .setTitle(title)
                .setDescription("Descargando artículo (PDF)")
                .setMimeType("application/pdf")
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Carpeta pública "Descargas" (no requiere permisos en Android 10+)
                req.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, name)
            } else {
                req.setDestinationInExternalFilesDir(ctx, Environment.DIRECTORY_DOWNLOADS, name)
            }
            (ctx.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager).enqueue(req)
            Toast.makeText(ctx, "Descargando… se guardará en Descargas", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(ctx, "No se pudo descargar", Toast.LENGTH_LONG).show()
        }
    }
}
