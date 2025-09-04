package com.example.actividadprueba.Funciones

object OPmatematicas {
    fun restar(valor1: Int,valor2: Int):Int{
        return  valor1-valor2
    }
    fun sumar(valor1: Int,valor2: Int):Int{
        return  valor1+valor2
    }
    fun multiplicar(valor1: Int,valor2: Int):Int{
        return  valor1*valor2
    }
    fun divi(valor1:Int,valor2: Int):Int{
        return try {
            valor1/valor2
        }catch (e:ArithmeticException){
            println("error dividir cero")
            return 0
        }finally {
            println("Finally")
        }


    }
}