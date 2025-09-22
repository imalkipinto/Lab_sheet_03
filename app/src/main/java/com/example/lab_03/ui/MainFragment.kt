package com.example.lab_03.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.example.lab_03.R

class MainFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val inputOne: EditText = view.findViewById(R.id.input_one)
        val inputTwo: EditText = view.findViewById(R.id.input_two)

        val addButton: Button = view.findViewById(R.id.btn_add)
        val subtractButton: Button = view.findViewById(R.id.btn_subtract)
        val multiplyButton: Button = view.findViewById(R.id.btn_multiply)
        val divideButton: Button = view.findViewById(R.id.btn_divide)

        fun parseInputs(): Pair<Double?, Double?> {
            val a = inputOne.text.toString().toDoubleOrNull()
            val b = inputTwo.text.toString().toDoubleOrNull()
            return Pair(a, b)
        }

        fun navigateToAnswer(result: Double) {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_view, AnswerFragment.newInstance(result))
                .addToBackStack(null)
                .commit()
        }

        addButton.setOnClickListener {
            val (a, b) = parseInputs()
            if (a != null && b != null) navigateToAnswer(a + b)
        }

        subtractButton.setOnClickListener {
            val (a, b) = parseInputs()
            if (a != null && b != null) navigateToAnswer(a - b)
        }

        multiplyButton.setOnClickListener {
            val (a, b) = parseInputs()
            if (a != null && b != null) navigateToAnswer(a * b)
        }

        divideButton.setOnClickListener {
            val (a, b) = parseInputs()
            if (a != null && b != null && b != 0.0) navigateToAnswer(a / b)
        }
    }
}


