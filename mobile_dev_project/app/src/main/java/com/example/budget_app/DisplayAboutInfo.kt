package com.example.budget_app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class DisplayAboutInfo : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display_about_info)
        //get the value of the TextView that will display the title
        val displayTitle= findViewById<TextView>(R.id.aboutTitleTextView)
        //display the result
        displayTitle.text =resources.getString(R.string.menu_option1)
        //get the value of the TextView that will display the group member names
        val displayNames = findViewById<TextView>(R.id.groupMembersTextView)
        //display the result
        displayNames.text =resources.getString(R.string.names1)+ resources.getString(R.string.names2)+ resources.getString(R.string.names3)
        //get the value of the TextView that will display the version of the app
        val displayVersion = findViewById<TextView>(R.id.versionTextView)
        //display the result
        displayVersion.text =resources.getString(R.string.version)
    }

}