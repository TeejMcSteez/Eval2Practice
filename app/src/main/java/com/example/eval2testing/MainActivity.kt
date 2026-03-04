package com.example.eval2testing

import Data
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.eval2testing.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), Frag1.mListener {
    private var binding: ActivityMainBinding? = null
    private val _binding get() = binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(_binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.main, Frag1.newInstance())
            .commit()
    }



    override fun nextButton1() {
        var data = listOf<Data>(
            Data(1, "goober"),
            Data(2, "doober"),
            Data(3, "boober"),
            Data(4, "aoober"),
            )
        supportFragmentManager.beginTransaction()
            .replace(R.id.main, DataFragment.newInstance(data))
            .addToBackStack(null)
            .commit()
    }
}