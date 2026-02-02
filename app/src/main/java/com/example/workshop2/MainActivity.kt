package com.example.workshop2

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {
    lateinit var btnCong: Button
    lateinit var res: TextView
    lateinit var btnTru: Button
    lateinit var btnNhan: Button
    lateinit var btnChia: Button
    lateinit var txtA: EditText
    lateinit var txtB: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnCong=findViewById(R.id.buttonOK)
        btnTru=findViewById(R.id.buttonCancel)
        btnNhan=findViewById(R.id.buttonCancel2)
        btnChia=findViewById(R.id.buttonCancel1)
        txtA=findViewById(R.id.NameText)
        txtB=findViewById(R.id.Number)
        res=findViewById(R.id.resl)

        btnCong.setOnClickListener(this)
        btnTru.setOnClickListener(this)
        btnNhan.setOnClickListener(this)
        btnChia.setOnClickListener(this)

    }

    override fun onClick(v: View?) {
        val a = txtA.text.toString().toDoubleOrNull()
        val b = txtB.text.toString().toDoubleOrNull()

        if (a == null || b== null) {
            txtA.setText("??")
            return
            }

        val result = when (v?.id) {
            R.id.buttonOK -> a + b
            R.id.buttonCancel -> a - b
            R.id.buttonCancel1 -> a * b
            R.id.buttonCancel2 -> {
                if (b == 0.0) {
                    txtA.setText("error")
                    return
                }
                a / b
            }
            else -> 0.0
        }

        res.setText(result.toString())
    }
}




