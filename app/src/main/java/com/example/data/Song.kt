package com.example.data

data class Song(
  val id: String,
  val title: String,
  val artist: String,
  val duration: String = "3:45",
  val audioUrl: String = ""
)
