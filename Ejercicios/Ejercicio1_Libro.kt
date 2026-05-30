class Libro(
    val titulo: String,
    val autor: String,
    val anioPublicacion: Int,
    val numeroPaginas: Int
) {

    fun mostrarDatos() {
        println("========================================")
        println("Informacion del libro : $titulo")
        println("========================================")
        println("Autor: $autor")
        println("Anio de publicacion: $anioPublicacion")
        println("Numero de paginas: $numeroPaginas")
    }
    fun verificarAntiguedad() {
        
        if (anioPublicacion < 2000) {
            println("Estado: Este libro es clasificado como ANTIGUO (antes del 2000).")
        } else {
            println("Estado: Este libro es clasificado como RECIENTE (del 2000 en adelante).")
        }
    }
}

fun main() {
    println("  Ejercicio 1: Clsase Libros ")

    val libro1 = Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, 860)
    
    val libro2 = Libro("El Psicoanalista", "John Katzenbach", 2002, 490)
    libro1.mostrarDatos()
    libro1.verificarAntiguedad()

    println() 

    libro2.mostrarDatos()
    libro2.verificarAntiguedad()
    
    println("========================================")
}