package com.example.artspace

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class ArtViewModel (private val savedStateHandle: SavedStateHandle) : ViewModel(){
    companion object {
        private const val KEY_CURRENT_INDEX = "current_index"
    }

    val artworks = listOf(
        ArtWork(
            imageResId = R.drawable.art1,
            titleResId = R.string.art1_title,
            artistResId = R.string.art1_artist,
            yearResId = R.string.art1_year
        ),
        ArtWork(
            imageResId = R.drawable.art2,
            titleResId = R.string.art2_title,
            artistResId = R.string.art2_artist,
            yearResId = R.string.art2_year
        ),
        ArtWork(
            imageResId = R.drawable.art3,
            titleResId = R.string.art3_title,
            artistResId = R.string.art3_artist,
            yearResId = R.string.art3_year
        ),
        ArtWork(
            imageResId = R.drawable.art4,
            titleResId = R.string.art4_title,
            artistResId = R.string.art4_artist,
            yearResId = R.string.art4_year
        ),
        ArtWork(
            imageResId = R.drawable.art5,
            titleResId = R.string.art5_title,
            artistResId = R.string.art5_artist,
            yearResId = R.string.art5_year
        )
    )

    var currentIndex: Int
        get() = savedStateHandle[KEY_CURRENT_INDEX] ?: 0
        set(value) {
            savedStateHandle[KEY_CURRENT_INDEX] = value.coerceIn(0, artworks.size - 1)
        }

    val currentArtwork: ArtWork
        get() = artworks[currentIndex]

    val isFirst: Boolean
        get() = currentIndex == 0

    val isLast: Boolean
        get() = currentIndex == artworks.size - 1

    fun next() {
        if (!isLast) {
            currentIndex++
        }
    }

    fun previous() {
        if (!isFirst) {
            currentIndex--
        }
    }
}