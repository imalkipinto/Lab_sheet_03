package com.example.lab_03.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.lab_03.R

class AnswerFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_answer, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val resultText: TextView = view.findViewById(R.id.txt_result)
        val backButton: Button = view.findViewById(R.id.btn_back)

        val result = arguments?.getDouble(ARG_RESULT) ?: 0.0
        resultText.text = getString(R.string.answer_format, result)

        backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        private const val ARG_RESULT = "arg_result"

        fun newInstance(result: Double): AnswerFragment {
            val fragment = AnswerFragment()
            fragment.arguments = Bundle().apply { putDouble(ARG_RESULT, result) }
            return fragment
        }
    }
}


