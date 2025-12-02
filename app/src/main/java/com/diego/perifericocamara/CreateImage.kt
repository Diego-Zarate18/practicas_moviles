package com.diego.perifericocamara

import android.content.Context
import java.io.File

fun createImageFile(context: Context): File {
    val timestamp = System.currentTimeMillis()
    val fileName = "IMG_$timestamp"
    return File.createTempFile(
        fileName,
        ".jpg",
        context.externalCacheDir
    )
}
