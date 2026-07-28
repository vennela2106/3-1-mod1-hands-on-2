package com.example.handson2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.inputText)
        val button = findViewById<Button>(R.id.processButton)
        val output = findViewById<TextView>(R.id.outputText)

        button.setOnClickListener {

            val command = input.text.toString().lowercase()

            val result = when {

                command.contains("hello") ->
                    "Perception : Hello detected\nReasoning : Greeting rule matched\nAction : Hello! Nice to meet you."

                command.contains("time") ->
                    "Perception : Time request detected\nReasoning : Time rule matched\nAction : Please check your phone for the current time."

                command.contains("weather") ->
                    "Perception : Weather request detected\nReasoning : Weather rule matched\nAction : It looks sunny today."

                command.contains("name") ->
                    "Perception : Name request detected\nReasoning : Name rule matched\nAction : I am a Rule-Based AI Agent."

                command.contains("bye") ->
                    "Perception : Goodbye detected\nReasoning : Exit rule matched\nAction : Goodbye! Have a nice day."

                else ->
                    "Perception : Unknown input\nReasoning : No matching rule\nAction : Sorry, I don't understand."
            }

            output.text = result
        }
    }
}