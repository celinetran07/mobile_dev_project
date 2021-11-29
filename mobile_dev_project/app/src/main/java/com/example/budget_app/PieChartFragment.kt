package com.example.budget_app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import  kotlinx.android.synthetic.main.fragment_pie_chart.*

/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 * A simple [Fragment] subclass.
 * Used to create the pie chart fragment
 */
class PieChartFragment : Fragment() {
    /**
     * onCreateView method is called when the Pie Chart fragment is displayed
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // return the pie chart fragment view
        return inflater!!.inflate(R.layout.fragment_pie_chart, container, false)

    }


}

