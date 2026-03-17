package com.example.PocketMeCANiV2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.PocketMeCANiV2.databinding.BottomSheetInfoBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SecondBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetInfoBinding? = null
    private val binding get() = _binding!!

    companion object {
        fun newInstance(buttonId: String): SecondBottomSheet {
            val fragment = SecondBottomSheet()
            val args = Bundle()
            args.putString("button_id", buttonId)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = BottomSheetInfoBinding.inflate(inflater, container, false)

        val buttonId = arguments?.getString("button_id")

        val contentRes = when(buttonId){
            "AFBtn" -> R.string.AFBtn_text


            "BPBtn" ->R.string.BPBtn_text


            "WWFBtn" ->R.string.WWFBtn_text

            else ->  R.string.no_info_text
        }

        //convert resources to ID text
        binding.infoText.text = getString(contentRes)

        binding.btnClose.setOnClickListener {
            dismiss()
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}