package com.example.mypcviewer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

// A single, reusable Bottom Sheet used to show the full details of any
// common problem: what's happening, how to fix it step by step, an
// important warning, and when the person should seek professional help.
//
// Every problem in BasicProblemsContent.kt opens this SAME Fragment -
// only the data passed in changes. Adding new problems in the future
// never requires creating a new Bottom Sheet, only adding a new
// Problem(...) entry to BasicProblemsContent.kt.
//
// This mirrors the same pattern used by TipBottomSheetFragment on the
// Tips screen, but is its own separate class so the two screens stay
// fully independent from each other.
class ProblemBottomSheetFragment : BottomSheetDialogFragment() {

    companion object {
        private const val ARG_TITLE = "arg_title"
        private const val ARG_WHATS_HAPPENING = "arg_whats_happening"
        private const val ARG_HOW_TO_FIX = "arg_how_to_fix"
        private const val ARG_IMPORTANT = "arg_important"
        private const val ARG_WHEN_TO_SEEK_HELP = "arg_when_to_seek_help"

        // Creates a new instance of this Bottom Sheet, already filled
        // with one specific problem's content.
        fun newInstance(problem: Problem): ProblemBottomSheetFragment {
            val fragment = ProblemBottomSheetFragment()
            val args = Bundle()
            args.putString(ARG_TITLE, problem.title)
            args.putString(ARG_WHATS_HAPPENING, problem.whatsHappening)
            args.putStringArrayList(ARG_HOW_TO_FIX, ArrayList(problem.howToFix))
            args.putString(ARG_IMPORTANT, problem.important)
            args.putString(ARG_WHEN_TO_SEEK_HELP, problem.whenToSeekHelp)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.bottom_sheet_problem, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()

        val titleView: TextView = view.findViewById(R.id.problemTitle)
        val whatsHappeningView: TextView = view.findViewById(R.id.problemWhatsHappening)
        val howToFixContainer: LinearLayout = view.findViewById(R.id.problemHowToFixContainer)
        val importantView: TextView = view.findViewById(R.id.problemImportant)
        val whenToSeekHelpView: TextView = view.findViewById(R.id.problemWhenToSeekHelp)

        titleView.text = args.getString(ARG_TITLE, "")
        whatsHappeningView.text = args.getString(ARG_WHATS_HAPPENING, "")
        importantView.text = args.getString(ARG_IMPORTANT, "")
        whenToSeekHelpView.text = args.getString(ARG_WHEN_TO_SEEK_HELP, "")

        // Build one numbered line per step (e.g. "1. Restart the router").
        val steps = args.getStringArrayList(ARG_HOW_TO_FIX) ?: arrayListOf()
        val inflater = LayoutInflater.from(requireContext())

        steps.forEachIndexed { index, step ->
            val stepView = inflater.inflate(
                R.layout.item_problem_step,
                howToFixContainer,
                false
            ) as TextView
            stepView.text = "${index + 1}. $step"
            howToFixContainer.addView(stepView)
        }
    }
}