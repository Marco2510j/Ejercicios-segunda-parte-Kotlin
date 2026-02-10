fun main (){
    /*
        // 1 - Ejercicios de Whe
        val dia = 6
        when (dia){
            1->println("Lunes")
            2->println("Martes")
            3->println("Miercoles")
            else ->println("Dia Invalido")

        }
    */
    /*
        // 2 When - Calificaion simple
        val calificacion = 7
        when (calificacion){
            10 -> println("Excelente")
            9 -> println("Muy Bine")
            8 -> println("Bien")
            else -> println("Reprobado")
       }*/
    /*
    // 3 When - Semaforo
    val  color = "azul"
    when(color){
        "verde" -> println("Avanza")
        "amarillo" -> println("Precaucion")
        "rojo" -> println("Alto")
        else -> println("Color invalido")
    }
     */
    /*
    // 4 When - Tipo de usuario
    val rol = "root"
    when (rol){
        in listOf("admin","user","invitado") -> println("Acceso Total")
        else -> println("Rol Desconocido")
    }
     */
    /*
    // 5 For - contar del 1 al 5
    for (i in 1..5){
        println(i)
    }
     */
    /*
    // 6 For - repetir un mensaje
    for (i in 1..3){
        println("Hola Kotlin")
    }
     */
    /*
    //For - Recorrer un Areglo
    val nombres = arrayOf("Ana","Luis","Carlos")
    for (i in nombres.indices){
        println(nombres[i])
    }
     */
    // 8 For - usar until
    val numeros = arrayOf(10, 20, 30)
    for (i in 0 until 3){
        println("indice $i")
    }


}
