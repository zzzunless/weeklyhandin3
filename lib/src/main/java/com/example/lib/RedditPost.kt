package com.example.lib

import java.time.LocalDate

class RedditPost(
    private var title: String,
    private var author: String
): Comparable<RedditPost> {

    private val date: LocalDate = LocalDate.now()
    private var score: Int = 1

    fun getAuthor(): String = author
    fun getTitle(): String = title
    fun getScore(): Int = score

    fun setAuthor(newAuthor: String){
        author = newAuthor
    }
    fun setTitle(newTitle: String){
        title = newTitle
    }
    fun setScore(newScore: Int){
        score = newScore
    }
    override fun compareTo(other: RedditPost): Int = score.compareTo(other.score)
}