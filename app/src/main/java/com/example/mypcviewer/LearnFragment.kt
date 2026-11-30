package com.example.mypcviewer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

// This is the "Learn" screen: a list of hardware categories, each one
// expandable to reveal a few short articles.
//
// All the actual content (which categories exist, and which articles
// belong to each one) lives in LearnContent.kt. This file only knows
// how to turn that data into views on screen - adding a new category or
// article later only means editing LearnContent.kt, never this file.
class LearnFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_learn, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categoriesContainer: LinearLayout = view.findViewById(R.id.categoriesContainer)
        val inflater = LayoutInflater.from(requireContext())

        // Build one expandable card per category, in the order they are
        // listed in LearnContent.kt.
        for (category in LearnContent.categories) {
            val categoryView = inflater.inflate(
                R.layout.item_learn_category,
                categoriesContainer,
                false
            )

            val icon: ImageView = categoryView.findViewById(R.id.categoryIcon)
            val title: TextView = categoryView.findViewById(R.id.categoryTitle)
            val header: LinearLayout = categoryView.findViewById(R.id.categoryHeader)
            val chevron: ImageView = categoryView.findViewById(R.id.categoryChevron)
            val articlesContainer: LinearLayout = categoryView.findViewById(R.id.articlesContainer)

            icon.setImageResource(category.iconRes)
            title.text = category.title

            // Build one small block per article that belongs to this category.
            for (article in category.articles) {
                val articleView = inflater.inflate(
                    R.layout.item_learn_article,
                    articlesContainer,
                    false
                )
                val articleTitle: TextView = articleView.findViewById(R.id.articleTitle)
                val articleDescription: TextView = articleView.findViewById(R.id.articleDescription)

                articleTitle.text = article.title
                articleDescription.text = article.description

                articlesContainer.addView(articleView)
            }

            // Tapping the header expands or collapses this category's articles.
            header.setOnClickListener {
                toggleCategory(articlesContainer, chevron)
            }

            categoriesContainer.addView(categoryView)
        }
    }

    // Shows or hides a category's articles with a short, simple fade
    // animation (150ms - fast and discreet), and rotates the chevron
    // icon to point up while expanded.
    private fun toggleCategory(articlesContainer: LinearLayout, chevron: ImageView) {
        val isExpanded = articlesContainer.visibility == View.VISIBLE

        if (isExpanded) {
            articlesContainer.animate()
                .alpha(0f)
                .setDuration(150)
                .withEndAction { articlesContainer.visibility = View.GONE }
                .start()
            chevron.animate().rotation(0f).setDuration(150).start()
        } else {
            articlesContainer.alpha = 0f
            articlesContainer.visibility = View.VISIBLE
            articlesContainer.animate()
                .alpha(1f)
                .setDuration(150)
                .start()
            chevron.animate().rotation(180f).setDuration(150).start()
        }
    }
}
