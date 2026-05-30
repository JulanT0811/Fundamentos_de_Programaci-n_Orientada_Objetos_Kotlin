open class Vehiculo(
    val marca: String,
    val modelo: String,
    val anio: Int
) {
    open fun mostrarDatos() {
        println(" Datos del Vehiculo:")
        println("   Marca: $marca")
        println("   Modelo: $modelo")
        println("   Anio: $anio")
    }
}
class Auto(
    marca: String,
    modelo: String,
    anio: Int,
    val numeroPuertas: Int // Atributo propio de la clase Auto
) : Vehiculo(marca, modelo, anio) {
    override fun mostrarDatos() {
        super.mostrarDatos() 
        println("   Numero de puertas: $numeroPuertas")
    }
}
class Motocicleta(
    marca: String,
    modelo: String,
    anio: Int,
    val cilindrada: Int // Atributo propio de la clase Motocicleta (ej. 250 cc)
) : Vehiculo(marca, modelo, anio) {
    override fun mostrarDatos() {
        super.mostrarDatos() 
        println("   Cilindrada: ${cilindrada}cc")
    }
}

fun main() {
    println(" Ejercicio 3: Herencia")
    val miAuto = Auto("Chevrolet", "Sail", 2022, 4)
    val miMoto = Motocicleta("Yamaha", "FZ25", 2024, 250)
    println("Mostrando informacion del auto:")
    miAuto.mostrarDatos()
    
    println("----------------------------------------")
    
    println("Mostrando informacion de la motocicleta:")
    miMoto.mostrarDatos()
    
    println("========================================")
}