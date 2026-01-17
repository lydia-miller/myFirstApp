package com.example.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.util.Log
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var titleTxt: TextView
    private lateinit var myDiamondImage: ImageView
    private lateinit var myButton: Button
    private lateinit var message: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        myDiamondImage=findViewById(R.id.imageViewDiamond)
        myButton=findViewById(R.id.myButton)
        message=findViewById(R.id.message)

        myButton.setOnClickListener {
            myDiamondImage.visibility=View.VISIBLE
            message.text="I am Poor!"
            Log.d("button", "button clicked ${message.text}")
        }

    }
}