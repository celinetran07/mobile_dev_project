package com.example.budget_app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import  kotlinx.android.synthetic.main.fragment_pie_chart.*

/**
 * A simple [Fragment] subclass.
 * Used to create the pie chart
 */
class PieChartFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater!!.inflate(R.layout.fragment_pie_chart, container, false)

    }


}

