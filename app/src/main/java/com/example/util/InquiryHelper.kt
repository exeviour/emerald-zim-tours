package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.data.SafariCatalog
import java.net.URLEncoder

object InquiryHelper {

    fun buildPlainMessage(
        name: String,
        interest: String,
        datesAndGroup: String,
        message: String,
        selectedPlaces: List<String>,
    ): String {
        val cleanName = name.trim()
        val cleanDates = datesAndGroup.trim().ifEmpty { "Flexible" }
        val cleanMessage = message.trim().ifEmpty { "No extra notes." }
        return buildString {
            append("Hello Exeviour! My name is ")
            append(cleanName)
            append(".\nInterested in: ")
            append(interest)
            if (selectedPlaces.isNotEmpty()) {
                append("\nPlaces of interest: ")
                append(selectedPlaces.joinToString(", "))
            }
            append("\nDates/Group: ")
            append(cleanDates)
            append("\nMessage: ")
            append(cleanMessage)
        }
    }

    fun buildWhatsAppUrl(
        message: String,
        phone: String = SafariCatalog.DEFAULT_WHATSAPP_PHONE,
    ): String {
        val encoded = URLEncoder.encode(message, "UTF-8").replace("+", "%20")
        return "https://wa.me/$phone?text=$encoded"
    }

    fun buildQuickChatUrl(
        phone: String = SafariCatalog.DEFAULT_WHATSAPP_PHONE,
    ): String = buildWhatsAppUrl(
        message = "Hello! I saw Emerald-Zw-Tours and would like to inquire about a safari or lodge trip.",
        phone = phone,
    )

    fun openExternalUrl(context: Context, url: String): Boolean {
        return try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
    }
}
