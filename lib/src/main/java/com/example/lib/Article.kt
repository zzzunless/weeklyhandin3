package com.example.lib

open class Article(
    protected val author: String,
    protected val title: String
)
{
    open fun publish(){
        println("This Article - $title is written by: $author")
    }

    override fun toString(): String {
        return "Article(title: $title, author: $author"
    }
}