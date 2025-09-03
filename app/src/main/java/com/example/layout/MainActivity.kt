package com.example.layout
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val emailEdit = findViewById<EditText>(R.id.EditTextEmail)
        val senhaEdit = findViewById<EditText>(R.id.EditTextSenha)
        val btnLogar = findViewById<Button>(R.id.ButtonLogar)
        val btnCadastrar = findViewById<Button>(R.id.ButtonCadastro)

        btnLogar.setOnClickListener {
            val email = emailEdit.text.toString()
            val senha = senhaEdit.text.toString()
            if (email == "email@gmail.com" && senha == "123") {
                val intent = Intent(this,Seguros::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Usuário ou senha inválida", Toast.LENGTH_LONG).show()
            }
        }
        btnCadastrar.setOnClickListener {

           var x = Intent(this, Activity_Cadastro::class.java)
            startActivity(x)
        }
    }
}

