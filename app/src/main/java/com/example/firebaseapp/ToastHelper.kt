package com.example.firebaseapp

import android.app.Activity
import android.content.Context
import android.view.View
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import org.valiktor.ConstraintViolationException
import org.valiktor.i18n.mapToMessage
import java.util.Locale

/** Displays a multi-line validation message (Snackbar on Activity so it works on Android 11+ / API 30+). */
fun showFullTextToast(context: Context, message: String) {
    if (context is Activity) {
        val root = context.findViewById<View>(android.R.id.content)
        val snackbar = Snackbar.make(root, message, Snackbar.LENGTH_LONG)
        snackbar.view.findViewById<TextView>(com.google.android.material.R.id.snackbar_text)?.apply {
            maxLines = 8
            isSingleLine = false
        }
        snackbar.show()
    } else {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }
}

/** Formats Valiktor constraint violations into a readable multi-line string. */
fun ConstraintViolationException.toReadableMessage(): String {
    return constraintViolations
        .mapToMessage(baseName = "messages", locale = Locale.ENGLISH)
        .joinToString("\n") { violation ->
            "${violation.property}: ${violation.message}"
        }
}
