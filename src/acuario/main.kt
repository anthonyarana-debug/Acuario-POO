package acuario

fun construirAcuario() {
    val acuario8 = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario8.imprimirTamano()
    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamano()
}

fun crearPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()
    println("Color del tiburón: ${tiburon.color}")
    tiburon.comer()
    println("Color del pez payaso: ${pezPayaso.color}")
    pezPayaso.comer()
}

fun iniciarSistema() {
    val perro = Perro("Rex")
    val gato = Gato("Mishi")
    println("Tipo: ${perro.tipo}")
    perro.realizarAccion()
    println("Tipo: ${gato.tipo}")
    gato.realizarAccion()
    val mascota1 = Mascota(especie = "Conejo", edad = 2, peso = 2.5)
    mascota1.mostrarInfo()
    val mascota2 = MascotaExotica(especie = "Iguana", edad = 3, peso = 1.2, habitat = "Tropical")
    mascota2.mostrarInfo()
}

fun main() {
    construirAcuario()
    crearPeces()
    iniciarSistema()
}