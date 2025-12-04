package com.fira.postest7_291

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.fira.postest7_291.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set toolbar sebagai ActionBar
        setSupportActionBar(binding.toolbarDetail)

        // Set title toolbar
        supportActionBar?.title = "Book Details"

        // Tombol back
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarDetail.setNavigationOnClickListener { finish() }

        // Ambil data dari Intent
        val title = intent.getStringExtra("title") ?: ""
        val original = intent.getStringExtra("original") ?: ""
        val cover = intent.getStringExtra("cover") ?: ""
        val release = intent.getStringExtra("release") ?: ""
        val desc = intent.getStringExtra("desc") ?: ""
        val pages = intent.getIntExtra("pages", 0)

        // Tampilkan ke View
        binding.tvTitle.text = title
        binding.tvOriginal.text = original
        binding.tvRelease.text = "Release: $release"
        binding.tvDesc.text = desc
        binding.tvPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgCover)
    }
}
