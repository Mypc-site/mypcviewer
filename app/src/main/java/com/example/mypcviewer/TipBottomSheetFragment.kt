package com.example.mypcviewer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

// A single, reusable Bottom Sheet used to show the full details of any
// tip: title, why it matters, step-by-step instructions, an important
// warning, and an extra recommendation.
//
// Every tip in TipsContent.kt opens this SAME Fragment - only the data
// passed in changes. Adding new tips in the future never requires
// creating a new Bottom Sheet, only adding a new Tip(...) entry to
// TipsContent.kt.
//
// The tip's data is passed in through "arguments" (a Bundle) instead of
// a direct object reference. This is the standard, safe way to pass data
// into a DialogFragment, since it survives things like screen rotation.
class TipBottomSheetFragment : BottomSheetDialogFragment() {

    companion object {
        private const val ARG_TITLE = "arg_title"
        private const val ARG_WHY_USEFUL = "arg_why_useful"
        private const val ARG_HOW_TO = "arg_how_to"
        private const val ARG_IMPORTANT = "arg_important"
        private const val ARG_EXTRA_TIP = "arg_extra_tip"

        // Creates a new instance of this Bottom Sheet, already filled
        // with one specific tip's content.
        fun newInstance(tip: Tip): TipBottomSheetFragment {
            val fragment = TipBottomSheetFragment()
            val args = Bundle()
            args.putString(ARG_TITLE, tip.title)
            args.putString(ARG_WHY_USEFUL, tip.whyUseful)
            args.putStringArrayList(ARG_HOW_TO, ArrayList(tip.howTo))
            args.putString(ARG_IMPORTANT, tip.important)
            args.putString(ARG_EXTRA_TIP, tip.extraTip)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.bottom_sheet_tip, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()

        val titleView: TextView = view.findViewById(R.id.tipTitle)
        val whyUsefulView: TextView = view.findViewById(R.id.tipWhyUseful)
        val howToContainer: LinearLayout = view.findViewById(R.id.tipHowToContainer)
        val importantView: TextView = view.findViewById(R.id.tipImportant)
        val extraTipView: TextView = view.findViewById(R.id.tipExtraTip)

        titleView.text = args.getString(ARG_TITLE, "")
        whyUsefulView.text = args.getString(ARG_WHY_USEFUL, "")
        importantView.text = args.getString(ARG_IMPORTANT, "")
        extraTipView.text = args.getString(ARG_EXTRA_TIP, "")

        // Build one numbered line per step (e.g. "1. Open Settings").
        val steps = args.getStringArrayList(ARG_HOW_TO) ?: arrayListOf()
        val inflater = LayoutInflater.from(requireContext())

        steps.forEachIndexed { index, step ->
            val stepView = inflater.inflate(
                R.layout.item_tip_step,
                howToContainer,
                false
            ) as TextView
            stepView.text = "${index + 1}. $step"
            howToContainer.addView(stepView)
        }
    }
}
