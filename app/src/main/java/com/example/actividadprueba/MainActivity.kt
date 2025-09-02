package com.example.actividadprueba

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.actividadprueba.Funciones.OPmatematicas
import  com.example.actividadprueba.Pesos.Convertor


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val convertirPeso:EditText=findViewById(R.id.ed_tranformar)
        val btnaccion:Button=findViewById(R.id.ed_calcular)
        val txtResultado:TextView=findViewById(R.id.mostrar)

        btnaccion.setOnClickListener {
            var montoPesosInt = convertirPeso.text.toString().toIntOrNull() ?: 0
            txtResultado.text="Resultado: "+Convertor.convertir_usd_String(montoPesosInt)
        }






        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}