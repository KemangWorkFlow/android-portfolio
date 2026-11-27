package com.irvansutresna.portfolio.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri

/**
 * Utilitas untuk membuka tautan eksternal (surel, web, telepon).
 *
 * Sengaja tidak crash ketika tidak ada aplikasi yang bisa menangani intent —
 * user cukup diberi toast.
 */
object ExternalLinkHandler {

    fun open(context: Context, url: String) {
        val uri = url.toUri()
        val intent = when {
            url.startsWith("mailto:") -> Intent(Intent.ACTION_SENDTO).apply {
                data = uri
            }

            url.startsWith("tel:") -> Intent(Intent.ACTION_DIAL).apply {
                data = uri
            }

            else -> Intent(Intent.ACTION_VIEW).apply {
                data = uri
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }

        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "Tidak ada aplikasi yang bisa membuka tautan ini.",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }
}
