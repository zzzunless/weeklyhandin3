package com.example.lib

class RedditFrontPage {
    private val posts: MutableList<RedditPost> = mutableListOf()
    fun deletePost(index: Int) {
        if (index>=0 && index < posts.size){
            posts.removeAt(index)
        } else {
            println("Invalid index: $index")
        }
    }
    fun addPost(post: RedditPost) {
        posts.add(post)
    }
    fun getPosts(): List<RedditPost> = posts.toList()
    fun size(): Int = posts.size
}