package com.example.mypcviewer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

// This is the "Tips" screen: a list of categories (Care, Performance,
// Maintenance), each one expandable to reveal a few tips. Tapping a tip
// opens a Bottom Sheet with its full details.
//
// All the actual content (categories, tips, and each tip's Bottom Sheet
// content) lives in TipsContent.kt. This file only knows how to turn
// that data into views on screen - adding a new category or tip later
// only means editing TipsContent.kt, never this file.
class TipsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_tips, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categoriesContainer: LinearLayout = view.findViewById(R.id.tipCategoriesContainer)
        val inflater = LayoutInflater.from(requireContext())

        // Build one expandable card per category, in the order they are
        // listed in TipsContent.kt.
        for (category in TipsContent.categories) {
            val categoryView = inflater.inflate(
                R.layout.item_tip_category,
                categoriesContainer,
                false
            )

            val title: TextView = categoryView.findViewById(R.id.tipCategoryTitle)
            val header: LinearLayout = categoryView.findViewById(R.id.tipCategoryHeader)
            val chevron: ImageView = categoryView.findViewById(R.id.tipCategoryChevron)
            val tipsContainer: LinearLayout = categoryView.findViewById(R.id.tipsContainer)

            title.text = category.title

            // Build one tappable row per tip that belongs to this category.
            for (tip in category.tips) {
                val tipRow = inflater.inflate(
                    R.layout.item_tip_row,
                    tipsContainer,
                    false
                ) as TextView

                tipRow.text = "\u2022 ${tip.title}"

                // Tapping a tip opens the shared Bottom Sheet with this
                // specific tip's content.
                tipRow.setOnClickListener {
                    val bottomSheet = TipBottomSheetFragment.newInstance(tip)
                    bottomSheet.show(parentFragmentManager, "TipBottomSheet")
                }

                tipsContainer.addView(tipRow)
            }

            // Tapping the header expands or collapses this category's tips.
            header.setOnClickListener {
                toggleCategory(tipsContainer, chevron)
            }

            categoriesContainer.addView(categoryView)
        }
    }

    // Shows or hides a category's tips with a short, simple fade
    // animation (150ms - fast and discreet), and rotates the chevron
    // icon to point up while expanded. Same behavior as the Learn screen.
    private fun toggleCategory(tipsContainer: LinearLayout, chevron: ImageView) {
        val isExpanded = tipsContainer.visibility == View.VISIBLE

        if (isExpanded) {
            tipsContainer.animate()
                .alpha(0f)
                .setDuration(150)
                .withEndAction { tipsContainer.visibility = View.GONE }
                .start()
            chevron.animate().rotation(0f).setDuration(150).start()
        } else {
            tipsContainer.alpha = 0f
            tipsContainer.visibility = View.VISIBLE
            tipsContainer.animate()
                .alpha(1f)
                .setDuration(150)
                .start()
            chevron.animate().rotation(180f).setDuration(150).start()
        }
    }
}
