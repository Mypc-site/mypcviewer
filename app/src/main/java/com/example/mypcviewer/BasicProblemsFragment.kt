package com.example.mypcviewer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

// This is the "Basic Problems" screen: a list of categories (Screen &
// Display, Performance, Internet & Wi-Fi, Sound & Audio, Mouse &
// Keyboard, Startup Issues), each one expandable to reveal a few common
// problems. Tapping a problem opens a Bottom Sheet with its full details.
//
// All the actual content lives in BasicProblemsContent.kt. This file
// only knows how to turn that data into views on screen - adding a new
// category or problem later only means editing BasicProblemsContent.kt,
// never this file.
class BasicProblemsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_basic_problems, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categoriesContainer: LinearLayout = view.findViewById(R.id.problemCategoriesContainer)
        val inflater = LayoutInflater.from(requireContext())

        // Build one expandable card per category, in the order they are
        // listed in BasicProblemsContent.kt.
        for (category in BasicProblemsContent.categories) {
            val categoryView = inflater.inflate(
                R.layout.item_problem_category,
                categoriesContainer,
                false
            )

            val title: TextView = categoryView.findViewById(R.id.problemCategoryTitle)
            val header: LinearLayout = categoryView.findViewById(R.id.problemCategoryHeader)
            val chevron: ImageView = categoryView.findViewById(R.id.problemCategoryChevron)
            val problemsContainer: LinearLayout = categoryView.findViewById(R.id.problemsContainer)

            title.text = category.title

            // Build one tappable row per problem that belongs to this category.
            for (problem in category.problems) {
                val problemRow = inflater.inflate(
                    R.layout.item_problem_row,
                    problemsContainer,
                    false
                ) as TextView

                problemRow.text = "\u2022 ${problem.title}"

                // Tapping a problem opens the shared Bottom Sheet with
                // this specific problem's content.
                problemRow.setOnClickListener {
                    val bottomSheet = ProblemBottomSheetFragment.newInstance(problem)
                    bottomSheet.show(parentFragmentManager, "ProblemBottomSheet")
                }

                problemsContainer.addView(problemRow)
            }

            // Tapping the header expands or collapses this category's problems.
            header.setOnClickListener {
                toggleCategory(problemsContainer, chevron)
            }

            categoriesContainer.addView(categoryView)
        }
    }

    // Shows or hides a category's problems with a short, simple fade
    // animation (150ms - fast and discreet), and rotates the chevron
    // icon to point up while expanded. Same behavior as Learn and Tips.
    private fun toggleCategory(problemsContainer: LinearLayout, chevron: ImageView) {
        val isExpanded = problemsContainer.visibility == View.VISIBLE

        if (isExpanded) {
            problemsContainer.animate()
                .alpha(0f)
                .setDuration(150)
                .withEndAction { problemsContainer.visibility = View.GONE }
                .start()
            chevron.animate().rotation(0f).setDuration(150).start()
        } else {
            problemsContainer.alpha = 0f
            problemsContainer.visibility = View.VISIBLE
            problemsContainer.animate()
                .alpha(1f)
                .setDuration(150)
                .start()
            chevron.animate().rotation(180f).setDuration(150).start()
        }
    }
}
