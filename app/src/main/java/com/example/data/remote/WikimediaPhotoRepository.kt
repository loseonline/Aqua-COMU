package com.example.data.remote

import android.text.Html
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale

data class WikimediaPhotoResult(
    val imageUrl: String,
    val author: String,
    val license: String,
    val sourceUrl: String
)

/**
 * Fetches verified, open-licensed photographs (CC0 / Public Domain / CC BY / CC BY-SA)
 * directly from the official Wikimedia Commons MediaWiki API using the species' scientific name.
 * No API key is required. Never fabricates authors, licenses, or URLs.
 */
object WikimediaPhotoRepository {

    private const val API_ENDPOINT = "https://commons.wikimedia.org/w/api.php"
    private const val USER_AGENT = "AquaCOMU/1.0 (https://comu.edu.tr; educational aquarium guide)"
    private const val CONNECT_TIMEOUT_MS = 7000
    private const val READ_TIMEOUT_MS = 9000

    private val allowedMimeTypes = setOf("image/jpeg", "image/png", "image/webp")
    private val blockedTitleTokens = listOf(
        "map", "range", "distribution", "diagram", "skeleton", "xray", "x-ray",
        "logo", "icon", "flag", "stamp", "chart", "cladogram", "drawing", "sketch",
        "lithograph", "plate", "illustration", "anatomy", "scale", "herbarium", "egg"
    )

    suspend fun fetchOpenLicensePhoto(scientificName: String): WikimediaPhotoResult? =
        withContext(Dispatchers.IO) {
            val cleanedName = scientificName
                .replace("var.", "")
                .replace("sp.", "")
                .replace(Regex("\\s+"), " ")
                .trim()
            if (cleanedName.isBlank()) return@withContext null

            val query = URLEncoder.encode("filetype:bitmap \"$cleanedName\"", "UTF-8")
            val primary = queryCommons(query)
            if (primary != null) return@withContext primary

            // Fallback without quotes for subspecies/hybrids/genera
            val broadQuery = URLEncoder.encode("filetype:bitmap $cleanedName", "UTF-8")
            queryCommons(broadQuery)
        }

    private fun queryCommons(encodedSearch: String): WikimediaPhotoResult? {
        val urlString = buildString {
            append(API_ENDPOINT)
            append("?action=query")
            append("&generator=search")
            append("&gsrnamespace=6")
            append("&gsrlimit=8")
            append("&gsrsearch=").append(encodedSearch)
            append("&prop=imageinfo")
            append("&iiprop=url|extmetadata|mime")
            append("&iiurlwidth=800")
            append("&format=json")
        }

        var conn: HttpURLConnection? = null
        return try {
            conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = CONNECT_TIMEOUT_MS
                readTimeout = READ_TIMEOUT_MS
                setRequestProperty("User-Agent", USER_AGENT)
                setRequestProperty("Accept", "application/json")
            }
            if (conn.responseCode != HttpURLConnection.HTTP_OK) return null

            val body = BufferedReader(InputStreamReader(conn.inputStream)).use { it.readText() }
            parseBestCandidate(body)
        } catch (_: Exception) {
            null
        } finally {
            conn?.disconnect()
        }
    }

    private fun parseBestCandidate(jsonBody: String): WikimediaPhotoResult? {
        val root = JSONObject(jsonBody)
        val pages = root.optJSONObject("query")?.optJSONObject("pages") ?: return null

        val candidates = mutableListOf<Pair<Int, WikimediaPhotoResult>>()
        val keys = pages.keys()
        while (keys.hasNext()) {
            val page = pages.optJSONObject(keys.next()) ?: continue
            val title = page.optString("title").lowercase(Locale.ROOT)
            val index = page.optInt("index", 99)

            if (blockedTitleTokens.any { token -> title.contains(token) }) continue

            val infoArr = page.optJSONArray("imageinfo") ?: continue
            if (infoArr.length() == 0) continue
            val info = infoArr.optJSONObject(0) ?: continue

            val mime = info.optString("mime").lowercase(Locale.ROOT)
            if (mime !in allowedMimeTypes) continue

            val thumbUrl = info.optString("thumburl").ifBlank { info.optString("url") }
            val descriptionUrl = info.optString("descriptionurl")
            if (!thumbUrl.startsWith("https://") || !descriptionUrl.startsWith("https://")) continue

            val ext = info.optJSONObject("extmetadata") ?: continue
            val licenseShort = ext.optJSONObject("LicenseShortName")?.optString("value").orEmpty().trim()
            if (!isOpenLicense(licenseShort)) continue

            val rawArtist = ext.optJSONObject("Artist")?.optString("value").orEmpty()
            val artist = cleanHtml(rawArtist).ifBlank { "Wikimedia Commons Katkıcısı" }
                .take(80)

            candidates.add(
                index to WikimediaPhotoResult(
                    imageUrl = thumbUrl,
                    author = artist,
                    license = licenseShort,
                    sourceUrl = descriptionUrl
                )
            )
        }

        return candidates.minByOrNull { it.first }?.second
    }

    private fun isOpenLicense(licenseShortName: String): Boolean {
        val norm = licenseShortName.lowercase(Locale.ROOT)
        if (norm.isBlank()) return false
        if (norm.contains("non-commercial") || norm.contains("nc") || norm.contains("nd")) return false
        return norm.contains("cc0") ||
            norm.contains("public domain") ||
            norm == "pd" ||
            norm.startsWith("pd-") ||
            norm.contains("cc by") ||
            norm.contains("cc-by") ||
            norm.contains("gfdl")
    }

    private fun cleanHtml(raw: String): String {
        if (raw.isBlank()) return ""
        return try {
            Html.fromHtml(raw, Html.FROM_HTML_MODE_COMPACT)
                .toString()
                .replace(Regex("\\s+"), " ")
                .trim()
        } catch (_: Exception) {
            raw.replace(Regex("<[^>]*>"), " ")
                .replace(Regex("\\s+"), " ")
                .trim()
        }
    }
}
