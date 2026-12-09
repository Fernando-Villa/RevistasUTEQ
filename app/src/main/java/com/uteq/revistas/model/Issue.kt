package com.uteq.revistas.model

import org.json.JSONObject

data class Issue(
    val id: String, val title: String, val volume: String, val number: String,
    val year: String, val date: String, val doi: String, val cover: String
) {
    companion object {
        // Claves reales de issues.php
        fun from(o: JSONObject) = Issue(
            id = o.optString("issue_id"),
            title = o.optString("title"),
            volume = o.optString("volume"),
            number = o.optString("number"),
            year = o.optString("year"),
            date = o.optString("date_published"),
            doi = o.optString("doi"),
            cover = o.optString("cover")
        )
    }
}
