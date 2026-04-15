package com.example.victormillansimplecoroutines

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn = findViewById<Button>(R.id.btnDownload)
        val txt = findViewById<TextView>(R.id.txtStatus)

        btn.setOnClickListener {

            txt.text = "Descarregant..."

            lifecycleScope.launch(Dispatchers.IO) {

                val time = Random.nextLong(3000, 5000)
                delay(time)

                launch(Dispatchers.Main) {
                    txt.text = "Descarregat correctament!"
                }
            }
        }
    }
}
