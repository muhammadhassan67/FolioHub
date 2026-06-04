package com.foliohub.app.data.model

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val category: String,
    val categoryColor: Int,
    val description: String,
    val coverUrl: String,
    val pdfUrl: String,
    val rating: Float,
    val pages: Int,
    val year: Int,
    val language: String = "English",
    val fileSize: String,
    val isFree: Boolean = true,
    var isDownloaded: Boolean = false,
    var downloadProgress: Int = 0,
    val tags: List<String> = emptyList()
)