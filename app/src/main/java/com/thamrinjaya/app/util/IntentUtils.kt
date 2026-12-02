package com.thamrinjaya.app.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import java.net.URLEncoder

object IntentUtils {

    fun openWhatsApp(context: Context, phoneNumber: String, message: String = "") {
        try {
            val cleanNumber = phoneNumber.replace(Regex("[^0-9]"), "")
            val encodedMsg = URLEncoder.encode(message, "UTF-8")
            val url = if (encodedMsg.isNotEmpty()) {
                "https://wa.me/$cleanNumber?text=$encodedMsg"
            } else {
                "https://wa.me/$cleanNumber"
            }
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Tidak dapat membuka WhatsApp", Toast.LENGTH_SHORT).show()
        }
    }

    fun openDialer(context: Context, phoneNumber: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Tidak dapat membuka Telepon", Toast.LENGTH_SHORT).show()
        }
    }

    fun openEmail(context: Context, email: String, subject: String = "", body: String = "") {
        try {
            val encodedSubject = Uri.encode(subject)
            val encodedBody = Uri.encode(body)
            val uri = Uri.parse("mailto:$email?subject=$encodedSubject&body=$encodedBody")
            val intent = Intent(Intent.ACTION_SENDTO, uri)
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Tidak dapat membuka Email", Toast.LENGTH_SHORT).show()
        }
    }

    fun openMapLocation(context: Context, query: String, label: String = "") {
        val mapTarget = query.trim().ifBlank { label.trim() }
        if (mapTarget.isBlank()) {
            Toast.makeText(context, "Lokasi belum tersedia", Toast.LENGTH_SHORT).show()
            return
        }

        val mapsUri = mapTarget.googleMapsUriOrNull()
        try {
            val uri = mapsUri ?: Uri.parse("geo:0,0?q=${Uri.encode(mapTarget)}")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            context.startActivity(intent)
        } catch (e: Exception) {
            // Fallback to Google Maps Web
            try {
                val webUri = mapsUri
                    ?: Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(mapTarget)}")
                val webIntent = Intent(Intent.ACTION_VIEW, webUri)
                context.startActivity(webIntent)
            } catch (err: Exception) {
                Toast.makeText(context, "Tidak dapat membuka Peta", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun String.googleMapsUriOrNull(): Uri? {
        val uri = Uri.parse(this)
        val host = uri.host?.lowercase() ?: return null
        val isGoogleMapsLink = host == "maps.app.goo.gl" ||
            host == "maps.google.com" ||
            (host == "goo.gl" && uri.path.orEmpty().startsWith("/maps")) ||
            ((host == "google.com" || host == "www.google.com") &&
                uri.path.orEmpty().startsWith("/maps"))

        return uri.takeIf {
            isGoogleMapsLink && (it.scheme == "https" || it.scheme == "http")
        }
    }

    fun openWebUrl(context: Context, url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Tidak dapat membuka Browser", Toast.LENGTH_SHORT).show()
        }
    }
}
