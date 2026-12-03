package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth


class RecuperarCuenta : ComponentActivity() {

    var txtUsuario: EditText? = null
    lateinit var  progressBar: ProgressBar
    lateinit var auth:FirebaseAuth


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar)

        progressBar = findViewById(R.id.progressBar)
        txtUsuario =  findViewById(R.id.txtUsuario)
        auth = FirebaseAuth.getInstance()

    }
fun Regresar(view:View){
    startActivity(Intent(this,MainActivity::class.java))
}
    fun EnviarPassword(view: View){
        val email = txtUsuario?.text.toString()

        if(!TextUtils.isEmpty(email)){
            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener(this){
                    task->
                    if(task.isSuccessful){
                        progressBar.visibility = View.VISIBLE
                        startActivity(Intent(this,MainActivity::class.java))
                    }else{
                        Toast.makeText(this, "Error al recuperar tu cuenta", Toast.LENGTH_LONG).show()
                    }
                }
        }
    }





}