package com.example.actividadprueba.Pesos

object Convertor {
    fun convertir_usd_double(valorPeso: Int):Double{
        var tipoCambio:Double = 900.0
        var resultado : Double = valorPeso/tipoCambio
        return resultado
    }
    fun convertir_usd_String(valorPeso: Int):String{
        var tipoCambio:Double = 900.0
        var resultado : Double = valorPeso/tipoCambio
        return resultado.toString()
    }
    fun convertir_usd_Int(valorPeso: Int):Int {
        var tipoCambio: Int = 900
        var resultado: Int = valorPeso / tipoCambio
        return resultado
    }

}
