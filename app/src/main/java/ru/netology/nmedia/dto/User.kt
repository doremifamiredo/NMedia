package ru.netology.nmedia.dto

data class User(
    val id: Long,
    val name: String,
    val avatar: String? = null
)