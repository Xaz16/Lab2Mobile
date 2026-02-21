package edu.istu.achipiga.lb2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var imageView: ImageView
    private lateinit var textViewTitle: TextView
    private lateinit var textViewArtist: TextView
    private lateinit var textViewYear: TextView
    private lateinit var buttonPrevious: Button
    private lateinit var buttonNext: Button

    private var currentIndex = 0

    private val artworks = ArtworkData.artworks

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_CURRENT_INDEX, 0)
        }

        displayArtwork(currentIndex)

        setupButtons()
    }

    private fun initViews() {
        imageView = findViewById(R.id.imageView)
        textViewTitle = findViewById(R.id.title)
        textViewArtist = findViewById(R.id.author)
        textViewYear = findViewById(R.id.year)
        buttonPrevious = findViewById(R.id.prevButton)
        buttonNext = findViewById(R.id.nextButton)
    }

    private fun displayArtwork(index: Int) {
        val artwork = artworks[index]

        imageView.setImageResource(artwork.imageResId)
        imageView.contentDescription = getString(artwork.descriptionResId)

        textViewTitle.text = getString(artwork.titleResId)
        textViewArtist.text = getString(artwork.artistResId)
        textViewYear.text = getString(artwork.yearResId)

        updateButtonsState()
    }

    private fun updateButtonsState() {
        buttonPrevious.isEnabled = currentIndex > 0

        buttonNext.isEnabled = currentIndex < artworks.size - 1
    }

    private fun setupButtons() {
        buttonPrevious.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                displayArtwork(currentIndex)
            }
        }

        buttonNext.setOnClickListener {
            if (currentIndex < artworks.size - 1) {
                currentIndex++
                displayArtwork(currentIndex)
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CURRENT_INDEX, currentIndex)
    }

    companion object {
        private const val KEY_CURRENT_INDEX = "current_index"
    }
}