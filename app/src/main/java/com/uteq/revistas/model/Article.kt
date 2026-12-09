package com.uteq.revistas.model

import org.json.JSONObject

data class Article(
    val title: String, val section: String, val abstract: String,
    val authors: String, val date: String, val doi: String,
    val htmlUrl: String, val pdfUrl: String
) {
    companion object {
        // Claves reales de pubs.php (el servicio escribe "galeys", sin la "l")
        fun from(o: JSONObject): Article {
            val arr = o.optJSONArray("authors")
            val authors = (0 until (arr?.length() ?: 0))
                .mapNotNull { arr?.optJSONObject(it)?.optString("nombres") }
                .filter { it.isNotBlank() }
                .joinToString(", ")
            return Article(
                title = o.optString("title"),
                section = o.optString("section"),
                abstract = o.optString("abstract"),
                authors = authors,
                date = o.optString("date_published"),
                doi = o.optString("doi"),
                htmlUrl = galley(o, "HTML"),
                pdfUrl = galley(o, "PDF")
            )
        }

        private fun galley(o: JSONObject, label: String): String {
            val g = o.optJSONArray("galeys") ?: return ""
            for (i in 0 until g.length()) {
                val item = g.optJSONObject(i) ?: continue
                if (item.optString("label").equals(label, ignoreCase = true))
                    return item.optString("UrlViewGalley")
            }
            return ""
        }
    }
}
