// Archivo: MainActivityRegistrar.kt

package com.example.mylogin5a

import android.content.ContentValues
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.mylogin5a.databinding.ActivityMainRegistrarBinding

class MainActivityRegistrar : AppCompatActivity() {

    private lateinit var bindingReqis: ActivityMainRegistrarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingReqis = ActivityMainRegistrarBinding.inflate(layoutInflater)
        val view = bindingReqis.root
        setContentView(view)

        //Creamos la conexion a la BD
        val dbServicios = DBHelperUsuario(this)

        val intentPrinci = Intent(this, MainActivity::class.java)

        bindingReqis.btnRegistrar.setOnClickListener {
            //Abrimos la BD para escribir
            val db = dbServicios.writableDatabase

            //Tomamos los valores de las cajas de texto
            val user = bindingReqis.txtNewUsuario.getText().toString()
            val pass = bindingReqis.txtNewPassword.getText().toString()
            val corr = bindingReqis.txtCorreo.getText().toString()
            val nom = bindingReqis.txtNombre.getText().toString()

            //Creamos una variable para colocar llave -> valor
            val newReg = ContentValues()
            newReg.put("userLogin", user)
            newReg.put("userPass", pass)
            newReg.put("userEmail", corr)
            newReg.put("userNombre", nom)

            val res = db.insert("usuarios", null, newReg)

            //Cerramos la BD
            db.close()

            //Evaluamos si se hizo el insert mediante la variable res
            if (res.toInt() == -1) {
                Toast.makeText(this, "No se pudo registrar el usuario", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Usuario regitrado con éxito", Toast.LENGTH_LONG).show()
                //Limpiamos las cajas
                bindingReqis.txtNewUsuario.text.clear()
                bindingReqis.txtNewPassword.text.clear()
                bindingReqis.txtCorreo.text.clear()
                bindingReqis.txtNombre.text.clear()
                // Se inicia la actividad principal tras el registro exitoso
                startActivity(intentPrinci)
            }
            }
        }
}