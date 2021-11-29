package com.example.budget_app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

/**
 *
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * AboutFragment class is a fragment that displays information about the project
 * members and the version.
 */

class AboutFragment : Fragment() {
    /**
     * Creates fragment view
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //returns fragment view
        return inflater!!.inflate(R.layout.fragment_about, container, false)
    }

}
