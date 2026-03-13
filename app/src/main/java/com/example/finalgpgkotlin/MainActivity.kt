package com.example.finalgpgkotlin

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    lateinit var email : EditText
    lateinit var password : EditText
    lateinit var login : Button

    var context : Context = this


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        email = findViewById(R.id.main_email)
        password = findViewById(R.id.main_password)
        login = findViewById(R.id.main_login)

        login.setOnClickListener {
            if(email.text.toString().trim().equals("")){
                email.setError("Email Id Required")
            }
            else if(password.text.toString().trim().equals("")){
                password.setError("Password Required")
            }
            else{
                Toast.makeText(context, "Login Successfully", Toast.LENGTH_LONG).show();
                Snackbar.make(it, "Login Successfully", Snackbar.LENGTH_SHORT).show();

            }
        }


    }
}