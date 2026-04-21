package com.example.surveoptics.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object ContactUtils {
    fun launchWhatsApp(context: Context, productName: String) {
        val phoneNumber = "+919082860698" // Replace with Surve Optics real number
        val message = "Hello Surve Optics, I am interested in the $productName. Can I get more details?"
        val url = "https://api.whatsapp.com/send?phone=$phoneNumber&text=${Uri.encode(message)}"

        try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(url)
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }
}