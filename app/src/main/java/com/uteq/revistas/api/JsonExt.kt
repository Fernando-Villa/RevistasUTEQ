package com.uteq.revistas.api

import org.json.JSONArray
import org.json.JSONObject

/** Devuelve el primer valor no nulo entre varias claves posibles. */
fun JSONObject.str(vararg keys: String): String {
    for (k in keys) if (has(k) && !isNull(k)) return optString(k).trim()
    return ""
}

fun JSONArray.objects(): List<JSONObject> =
    (0 until length()).mapNotNull { optJSONObject(it) }
