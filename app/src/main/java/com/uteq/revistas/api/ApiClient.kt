package com.uteq.revistas.api

import android.content.Context
import android.net.Uri
import com.android.volley.DefaultRetryPolicy
import com.android.volley.NoConnectionError
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.TimeoutError
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray
import org.json.JSONObject

enum class ApiError { NO_CONNECTION, TIMEOUT, SERVER, PARSE }

/** Servicio común de Volley: una sola cola y un solo método GET para toda la app. */
object ApiClient {
    const val BASE_URL = "https://revistas.uteq.edu.ec/ws/"

    private var queue: RequestQueue? = null
    private fun queue(ctx: Context) =
        queue ?: Volley.newRequestQueue(ctx.applicationContext).also { queue = it }

    fun get(
        ctx: Context,
        endpoint: String,
        params: Map<String, String> = emptyMap(),
        onSuccess: (JSONArray) -> Unit,
        onError: (ApiError) -> Unit
    ) {
        val builder = Uri.parse(BASE_URL + endpoint).buildUpon()
        params.forEach { (k, v) -> builder.appendQueryParameter(k, v) }

        val req = StringRequest(Request.Method.GET, builder.build().toString(),
            { body ->
                try { onSuccess(toArray(body)) } catch (e: Exception) { onError(ApiError.PARSE) }
            },
            { err ->
                onError(when (err) {
                    is NoConnectionError -> ApiError.NO_CONNECTION
                    is TimeoutError -> ApiError.TIMEOUT
                    else -> ApiError.SERVER
                })
            })
        req.retryPolicy = DefaultRetryPolicy(10_000, 1, 1f)
        queue(ctx).add(req)
    }

    /** Acepta [ ... ] o { "data": [ ... ] } (o cualquier objeto que contenga un arreglo). */
    private fun toArray(body: String): JSONArray {
        val t = body.removePrefix("\uFEFF").trim()
        if (t.startsWith("[")) return JSONArray(t)
        val obj = JSONObject(t)
        for (k in listOf("data", "items", "results", "journals", "issues", "pubs")) {
            obj.optJSONArray(k)?.let { return it }
        }
        obj.keys().forEach { k -> obj.optJSONArray(k)?.let { return it } }
        return JSONArray()
    }
}
