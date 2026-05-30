class LibroBiblioteca(
    val id: String,
    val titulo: String,
    val autor: String
) {
    var estado: String = "disponible"
        private set 
    fun cambiarAPrestado(): Boolean {
        if (estado == "disponible") {
            estado = "prestado"
            return true
        }
        return false
    }

    fun cambiarADisponible(): Boolean {
        if (estado == "prestado") {
            estado = "disponible"
            return true
        }
        return false
    }

    fun mostrarInfo() {
        val indicador = if (estado == "disponible") " Disponible" else " Prestado"
        println("ID: $id | Titulo: $titulo | Autor: $autor | Estado: $indicador")
    }
}
class GestionBiblioteca {
    private val listaLibros = mutableListOf<LibroBiblioteca>()
    fun registrarLibro(libro: LibroBiblioteca) {
        if (listaLibros.any { it.id == libro.id }) {
            println("Error: Ya existe un libro registrado con el ID: ${libro.id}")
        } else {
            listaLibros.add(libro)
            println("Libro registrado con exito: \"${libro.titulo}\"")
        }
    }
    fun listarLibrosDisponibles() {
        val disponibles = listaLibros.filter { it.estado == "disponible" }
        if (disponibles.isEmpty()) {
            println("No hay libros disponibles en este momento.")
        } else {
            println(" LISTA DE LIBROS DISPONIBLES")
            for (libro in disponibles) {
                libro.mostrarInfo()
            }
        }
    }
    fun prestarLibro(id: String) {
        val libro = listaLibros.find { it.id == id }
        if (libro == null) {
            println("Error: El libro con ID $id no existe en el sistema.")
            return
        }
        if (libro.cambiarAPrestado()) {
            println("El libro \"${libro.titulo}\" ha sido prestado exitosamente.")
        } else {
            println("Error: El libro \"${libro.titulo}\" ya se encuentra PRESTADO.")
        }
    }
    
    fun devolverLibro(id: String) {
        val libro = listaLibros.find { it.id == id }
        if (libro == null) {
            println("Error: El libro con ID $id no existe en el sistema.")
            return
        }
        if (libro.cambiarADisponible()) {
            println("El libro \"${libro.titulo}\" fue devuelto con exito al inventario.")
        } else {
            println("Error: El libro \"${libro.titulo}\" no se puede devolver porque ya estaba DISPONIBLE.")
        }
    }
    fun buscarLibroPorTitulo(busqueda: String) {
        val resultados = listaLibros.filter { it.titulo.contains(busqueda, ignoreCase = true) }
        if (resultados.isEmpty()) {
            println("No se encontraron libros que coincidan con: \"$busqueda\"")
        } else {
            println("RESULTADOS DE BUSQUEDA PARA: \"$busqueda\"")
            for (libro in resultados) {
                libro.mostrarInfo()
            }
        }
    }
}
fun main() {
    val biblioteca = GestionBiblioteca()
    biblioteca.registrarLibro(LibroBiblioteca("L001", "Cien anios de soledad", "Gabriel Garcia Marquez"))
    biblioteca.registrarLibro(LibroBiblioteca("L002", "El codigo Da Vinci", "Dan Brown"))
    biblioteca.registrarLibro(LibroBiblioteca("L003", "Antologia Poetica", "Jorge Luis Borges"))

    println("==================================================")
    println("Simulacion de operaciones de la biblioteca")
    println("==================================================")
    biblioteca.listarLibrosDisponibles()
    println("--------------------------------------------------")
    println("Accion: Solicitando prestamo de L001...")
    biblioteca.prestarLibro("L001")
    println("Accion: Intentando volver a prestar L001...")
    biblioteca.prestarLibro("L001")
    println("--------------------------------------------------")
    biblioteca.listarLibrosDisponibles()
    println("--------------------------------------------------")
    println("Accion: Buscando libro con la palabra 'Da Vinci'...")
    biblioteca.buscarLibroPorTitulo("Da Vinci")
    println("--------------------------------------------------")
    println("Accion: Devolviendo el libro L001...")
    biblioteca.devolverLibro("L001")
    println("Accion: Intentando devolver el libro L002 (que no ha sido prestado)...")
    biblioteca.devolverLibro("L002")
    println("==================================================")
}