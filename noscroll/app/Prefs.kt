package com.noscroll.app

import android.content.Context

object Prefs {
    private const val FILE = "noscroll_prefs"

    const val ENABLED = "enabled"                 // master switch
    const val BLOCK_FEED_REELS = "block_feed_reels" // reels opened from home feed / profiles
    const val ONE_REEL_ONLY = "one_reel_only"     // DM reel: can't swipe to the next one
    const val BLOCK_EXPLORE = "block_explore"     // no scrolling the Explore grid

    private fun sp(c: Context) = c.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun get(c: Context, key: String): Boolean = sp(c).getBoolean(key, true)
    fun set(c: Context, key: String, value: Boolean) = sp(c).edit().putBoolean(key, value).apply()
}
