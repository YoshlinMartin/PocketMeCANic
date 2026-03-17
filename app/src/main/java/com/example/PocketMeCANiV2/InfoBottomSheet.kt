package com.example.PocketMeCANiV2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.example.PocketMeCANiV2.databinding.BottomSheetInfoBinding
import com.example.PocketMeCANiV2.R
import com.google.android.material.bottomsheet.BottomSheetBehavior

class InfoBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetInfoBinding? = null
    private val binding get() = _binding!!

    companion object {
        fun newInstance(buttonId: String): InfoBottomSheet {
            val fragment = InfoBottomSheet()
            val args = Bundle()
            args.putString("button_id", buttonId)
            fragment.arguments = args
            return fragment
        }
    }

    //This is the MAP that replaces 40 when statements
    private val popupData : Map<String, Int> = mapOf(
        //First row of buttons
        "buttonA1" to R.string.buttonA1_text,

        "buttonA2" to R.string.buttonA2_text,

        "buttonA3" to R.string.buttonA3_text,

        "buttonA4" to R.string.buttonA4_text,

        "buttonA5" to R.string.buttonA5_text,

        "buttonA6" to R.string.buttonA6_text,

        "buttonA7" to R.string.buttonA7_text,

        "buttonA8" to R.string.buttonA8_text,

        //second row of buttons
        "buttonB1" to R.string.buttonB1_text,

        "buttonB2" to R.string.buttonB2_text,

        "buttonB3" to R.string.buttonB3_text,

        "buttonB4" to R.string.buttonB4_text,

        "buttonB5" to R.string.buttonB5_text,

        "buttonB6" to R.string.buttonB6_text,

        "buttonB7" to R.string.buttonB7_text,

        "buttonB8" to R.string.buttonB8_text,

        //third row of buttons
        "buttonC1" to R.string.buttonC1_text,

        "buttonC2" to R.string.buttonC2_text,

        "buttonC3" to R.string.buttonC3_text,

        "buttonC4" to R.string.buttonC4_text,

        "buttonC5" to R.string.buttonC5_text,

        "buttonC6" to R.string.buttonC6_text,

        "buttonC7" to R.string.buttonC7_text,

        "buttonC8" to R.string.buttonC8_text,

        //fourth row of buttons
        "buttonD1" to R.string.buttonD1_text,

        "buttonD2" to R.string.buttonD2_text,

        "buttonD3" to R.string.buttonD3_text,

        "buttonD4" to R.string.buttonD4_text,

        "buttonD5" to R.string.buttonD5_text,

        "buttonD6" to R.string.buttonD6_text,

        "buttonD7" to R.string.buttonD7_text,

        "buttonD8" to R.string.buttonD8_text,


        //fifth row of buttons
        "buttonE1" to R.string.buttonE1_text,

        "buttonE2" to R.string.buttonE2_text,

        "buttonE3" to R.string.buttonE3_text,

        "buttonE4" to R.string.buttonE4_text,

        "buttonE5" to R.string.buttonE5_text,

        "buttonE6" to R.string.buttonE6_text,

        "buttonE7" to R.string.buttonE7_text,

        "buttonE8" to R.string.buttonE8_text
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = BottomSheetInfoBinding.inflate(inflater, container, false)

        //  Get which button was clicked
        val buttonId = arguments?.getString("button_id")

        //  Get the correct content from the map
        val content = popupData[buttonId]

        //  Set the text (replace textViewInfo with your actual TextView ID)
        binding.infoText.text = content?.let { getString(it) } ?: "No information available"

        binding.btnClose.setOnClickListener {
            dismiss()
        }

        return binding.root
    }

    override fun onStart() {
        super.onStart()

        val bottomSheet = dialog?.findViewById<View>(
            com.google.android.material.R.id.design_bottom_sheet
        )

        bottomSheet?.let { sheet ->
            val behavior = BottomSheetBehavior.from(sheet)
            sheet.layoutParams.height =
                (resources.displayMetrics.heightPixels * 0.9).toInt()
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}