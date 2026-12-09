package com.uteq.revistas.model

import org.json.JSONObject

data class Journal(
    val id: String, val name: String, val acronym: String,
    val description: String, val cover: String
) {
    companion object {
        // Claves reales de journals.php
        fun from(o: JSONObject) = Journal(
            id = o.optString("journal_id"),
            name = o.optString("name"),
            acronym = o.optString("abbreviation"),
            description = o.optString("description"),
            cover = o.optString("portada")
        )
    }
}
