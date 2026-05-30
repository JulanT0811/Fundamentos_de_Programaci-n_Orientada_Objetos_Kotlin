interface MetodoPago {
    fun procesarPago(monto: Double)
}
class PagoEfectivo : MetodoPago {
    override fun procesarPago(monto: Double) {
        println(" [Efectivo] Pago registrado con exito.")
        println("   Monto neto: $$monto. Sin recargo por pasarelas.")
    }
}
class PagoTarjeta(val tarjeta: String, val franquicia: String) : MetodoPago {
    override fun procesarPago(monto: Double) {
        if (tarjeta.length >= 4) {
            val ultimosDigitos = tarjeta.takeLast(4)
            println("[Tarjeta] Conectando con la franquicia $franquicia...")
            println("   Monto: $$monto cargado a la tarjeta terminada en *$ultimosDigitos. Aprobado.")
        } else {
            println(" Error: Numero de tarjeta invalido.")
        }
    }
}
class PagoTransferencia(val banco: String) : MetodoPago {
    override fun procesarPago(monto: Double) {
        println("[Transferencia] Registrando transaccion desde: $banco.")
        println(" Monto a verificar: $$monto. Verificando fondos en la red interbancaria.")
    }
}
fun main() {
    println("Ejercicio 4: Polimorfismo")
    val listaMetodos: List<MetodoPago> = listOf(
        PagoEfectivo(),
        PagoTarjeta("4557881234561122", "Visa"),
        PagoTransferencia("Banco Pichincha")
    )
    
    val totalCompra = 125.75
    println("Procesando Carrito de Compras...")
    println("----------------------------------------")

    for (metodo in listaMetodos) {
        metodo.procesarPago(totalCompra)
        println("----------------------------------------")
    }
}