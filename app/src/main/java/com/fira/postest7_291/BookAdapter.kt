package com.fira.postest7_291

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.fira.postest7_291.databinding.ItemBookBinding
import com.bumptech.glide.Glide

class BookAdapter(private var list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    private fun showDetailPopup(context: Context, book: Book) {

        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 120)
        }

        val cover = ImageView(context).apply {
            layoutParams = ViewGroup.LayoutParams(500, 700)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }

        val title = TextView(context).apply {
            textSize = 22f
            setPadding(0, 20, 0, 10)
            text = book.title
        }

        val originalTitle = TextView(context).apply {
            textSize = 18f
            setPadding(0, 5, 0, 20)
            text = book.originalTitle
        }

        val release = TextView(context).apply {
            textSize = 14f
            setPadding(0, 0, 0, 10)
            text = "Release: ${book.releaseDate}"
        }

        val description = TextView(context).apply {
            textSize = 15f
            setPadding(0, 15, 0, 20)
            text = book.description
        }

        val pages = TextView(context).apply {
            textSize = 14f
            setPadding(0, 10, 0, 0)
            text = "Pages: ${book.pages}"
        }

        layout.addView(cover)
        layout.addView(title)
        layout.addView(originalTitle)
        layout.addView(release)
        layout.addView(description)
        layout.addView(pages)

        Glide.with(context)
            .load(book.cover)
            .into(cover)

        val titleHeader = TextView(context).apply {
            text = "Detail Book"
            textSize = 20f
            setPadding(30, 40, 30, 40)
            setTextColor(android.graphics.Color.WHITE)
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
        }


        AlertDialog.Builder(context)
            .setCustomTitle(titleHeader)
            .setView(layout)
            .setPositiveButton("Close", null)
            .show()

    }

    inner class ViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtTitle.text = book.title
            binding.txtoriginal.text = book.releaseDate


            Glide.with(binding.root.context)
                .load(book.cover)
                .into(binding.imgCover)

            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, DetailActivity::class.java)

                intent.putExtra("title", book.title)
                intent.putExtra("original", book.originalTitle)
                intent.putExtra("cover", book.cover)
                intent.putExtra("release", book.releaseDate)
                intent.putExtra("desc", book.description)
                intent.putExtra("pages", book.pages)

                context.startActivity(intent)
            }

        }
    }
}
