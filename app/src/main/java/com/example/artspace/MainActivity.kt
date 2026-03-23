package com.example.artspace

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.SavedStateViewModelFactory
import com.example.artspace.databinding.ActivityMainBinding
import kotlin.getValue


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: ArtViewModel by viewModels {
        SavedStateViewModelFactory(application, this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        updateUI()
    }

    private fun setupUI() {
        binding.buttonPrevious.setOnClickListener {
            viewModel.previous()
            updateUI()
        }

        binding.buttonNext.setOnClickListener {
            viewModel.next()
            updateUI()
        }
    }

    private fun updateUI() {
        val artwork = viewModel.currentArtwork

        val title = getString(artwork.titleResId)
        val artist = getString(artwork.artistResId)
        val year = getString(artwork.yearResId)

        binding.imageViewArt.setImageResource(artwork.imageResId)
        binding.textTitle.text = title
        binding.textArtist.text = artist
        binding.textYear.text = year

        binding.imageViewArt.contentDescription = getString(
            R.string.art_image_description,
            title,
            artist,
            year
        )

        val isFirst = viewModel.isFirst
        val isLast = viewModel.isLast

        binding.buttonPrevious.isEnabled = !isFirst
        binding.buttonNext.isEnabled = !isLast

        binding.buttonPrevious.contentDescription = getString(
            if (isFirst)
                R.string.cd_previous_artwork_disabled
            else
                R.string.cd_previous_artwork
        )

        binding.buttonNext.contentDescription = getString(
            if (isLast)
                R.string.cd_next_artwork_disabled
            else
                R.string.cd_next_artwork
        )
    }
}