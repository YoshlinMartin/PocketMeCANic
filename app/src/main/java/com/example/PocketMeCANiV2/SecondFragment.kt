package com.example.PocketMeCANiV2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button


class SecondFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_second, container, false)

        val AFBtn = view.findViewById<Button>(R.id.AFBtn)
        val BPBtn = view.findViewById<Button>(R.id.BPBtn)
        val WWFBtn = view.findViewById<Button>(R.id.WWFBtn)

        AFBtn.setOnClickListener {
            val bottomSheet = SecondBottomSheet.newInstance("AFBtn")
            bottomSheet.show(parentFragmentManager, "SecondBottomSheet")
        }

        BPBtn.setOnClickListener {
            val bottomSheet = SecondBottomSheet.newInstance("BPBtn")
            bottomSheet.show(parentFragmentManager, "SecondBottomSheet")
        }

        WWFBtn.setOnClickListener {
            val bottomSheet = SecondBottomSheet.newInstance("WWFBtn")
            bottomSheet.show(parentFragmentManager, "SecondBottomSheet")
        }

        return view
    }
}