class ProductoInventario(
    val codigo: String,
    val nombre: String,
    private var precio: Double, 
    private var stock: Int      
) {

    init {
        if (precio < 0.0) {
            precio = 0.0
            println("Alerta: El precio inicial no puede ser negativo. Se establecio en 0.0")
        }
        if (stock < 0) {
            stock = 0
            println("Alerta: El stock inicial no puede ser negativo. Se establecio en 0")
        }
    }
    fun consultarProducto() {
        println(" Producto: $nombre | Codigo: $codigo")
        println("   Precio actual: $$precio")
        println("   Stock disponible: $stock unidades")
    }
    fun aumentarStock(cantidad: Int) {
        if (cantidad > 0) {
            stock += cantidad
            println(" Se aumentaron $cantidad unidades al stock de $nombre.")
        } else {
            println(" Error: La cantidad a aumentar debe ser mayor a cero.")
        }
    }
    fun disminuirStock(cantidad: Int) {
        if (cantidad <= 0) {
            println(" Error: La cantidad a disminuir debe ser mayor a cero.")
            return
        }

        if (stock - cantidad >= 0) {
            stock -= cantidad
            println("️ Se retiraron $cantidad unidades del stock de $nombre.")
        } else {
            println(" Error: No se puede disminuir $cantidad unidades. El stock quedaria en negativo. Stock actual: $stock")
        }
    }
    fun cambiarPrecio(nuevoPrecio: Double) {
        if (nuevoPrecio >= 0.0) {
            precio = nuevoPrecio
            println("El precio de $nombre cambio exitosamente a: $$precio")
        } else {
            println("Error: El precio no puede ser negativo. No se aplico el cambio.")
        }
    }
}

fun main() {
    println(" Ejercicio 2: Encapsulamiento ")
    val producto = ProductoInventario("PROD-001", "Laptop Asus", 850.00, 10)
    
    producto.consultarProducto()
    println("----------------------------------------")
    producto.aumentarStock(5)
    producto.cambiarPrecio(899.99)
    producto.consultarProducto()
    println("----------------------------------------")
    producto.disminuirStock(4)
    producto.consultarProducto()
    println("----------------------------------------")
    println("Prueba de seguridad 1: Intentar poner precio negativo")
    producto.cambiarPrecio(-15.0) 
    println("Prueba de seguridad 2: Intentar dejar el stock bajo cero")
    producto.disminuirStock(20) 
    println("Consulta final para verificar que los datos no se corrompieron:")
    producto.consultarProducto()
    println("========================================")
}