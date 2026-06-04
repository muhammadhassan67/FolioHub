package com.foliohub.app.utils

import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.widget.Toast
import com.foliohub.app.data.model.Book

object DownloadUtils {

    fun downloadBook(context: Context, book: Book) {
        try {
            val fileName = "${book.title.replace(" ", "_")}.pdf"
            val request = DownloadManager.Request(Uri.parse(book.pdfUrl))
                .setTitle(book.title)
                .setDescription("Downloading ${book.title}...")
                .setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                )
                .setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    "FolioHub/$fileName"
                )
                .setAllowedOverMetered(true)
                .setAllowedOverRoaming(true)

            val downloadManager =
                context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val downloadId = downloadManager.enqueue(request)

            Toast.makeText(
                context,
                "⬇️ Downloading: ${book.title}",
                Toast.LENGTH_SHORT
            ).show()

            // Listen for completion
            val receiver = object : BroadcastReceiver() {
                override fun onReceive(ctx: Context?, intent: Intent?) {
                    val id = intent?.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1)
                    if (id == downloadId) {
                        Toast.makeText(
                            context,
                            "✅ Downloaded: ${book.title}",
                            Toast.LENGTH_LONG
                        ).show()
                        try {
                            context.unregisterReceiver(this)
                        } catch (e: Exception) { }
                    }
                }
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.registerReceiver(
                    receiver,
                    IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE),
                    Context.RECEIVER_NOT_EXPORTED
                )
            } else {
                context.registerReceiver(
                    receiver,
                    IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE)
                )
            }

        } catch (e: Exception) {
            Toast.makeText(
                context,
                "❌ Download failed. Check internet connection.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun openDownloadedBook(context: Context, book: Book) {
        val fileName = "${book.title.replace(" ", "_")}.pdf"
        val file = java.io.File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "FolioHub/$fileName"
        )
        if (file.exists()) {
            val uri = androidx.core.content.FileProvider.getUriForFile(
                context,
                "${context.packageName}.provider",
                file
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(context, "No PDF viewer installed", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(context, "File not found. Please download first.", Toast.LENGTH_SHORT).show()
        }
    }

    fun isBookDownloaded(context: Context, book: Book): Boolean {
        val fileName = "${book.title.replace(" ", "_")}.pdf"
        val file = java.io.File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            "FolioHub/$fileName"
        )
        return file.exists()
    }
}