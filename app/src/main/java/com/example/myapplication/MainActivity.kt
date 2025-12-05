package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 1. Sets the layout file (activity_main.xml) for this Activity
        setContentView(R.layout.activity_main)

        // 2. Find the Button view defined in the XML by its ID
        val clickMeButton: Button = findViewById(R.id.clickMeButton)

        // 3. Set a listener that executes code when the button is clicked
        clickMeButton.setOnClickListener {
            // 4. Create and display a short Toast message when the button is pressed
            Toast.makeText(this, "Button Clicked!", Toast.LENGTH_SHORT).show() //
        }
    }
}