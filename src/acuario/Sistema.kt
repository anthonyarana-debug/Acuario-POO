package acuario

// Interfaz
interface Accion {
    fun realizarAccion()
}

// Clase abstracta
abstract class Animal(val nombre: String) {
    abstract val sonido: String
    abstract val tipo: String
}

// Clase base open
open class Mascota(
    val especie: String,
    open var edad: Int = 1,
    open var peso: Double = 1.0
) {
    open val descripcion: String
        get() = "Especie: $especie, Edad: $edad años, Peso: $peso kg"

    open var energia: Double = 0.0
        get() = peso * 10.0

    fun mostrarInfo() {
        println("--- Mascota ---")
        println(descripcion)
        println("Energía: $energia")
    }
}

// Subclases que heredan de Animal e implementan Accion
class Perro(nombre: String) : Animal(nombre), Accion {
    override val sonido = "Guau"
    override val tipo = "Mamífero"
    override fun realizarAccion() {
        println("$nombre dice: $sonido y mueve la cola")
    }
}

class Gato(nombre: String) : Animal(nombre), Accion {
    override val sonido = "Miau"
    override val tipo = "Mamífero"
    override fun realizarAccion() {
        println("$nombre dice: $sonido y se estira")
    }
}

// Subclase que hereda de Mascota
class MascotaExotica(
    especie: String,
    override var edad: Int = 1,
    override var peso: Double = 0.5,
    val habitat: String
) : Mascota(especie, edad, peso) {
    override val descripcion: String
        get() = "Especie: $especie, Edad: $edad años, Peso: $peso kg, Hábitat: $habitat"
}