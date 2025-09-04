package proyecto

// Clase abstracta Persona
abstract class Persona(val nombre: String, val edad: Int) {
    abstract fun rol()
}

// Interfaz
interface AccionPersona {
    fun trabajar()
}

// Clase Estudiante
class Estudiante(nombre: String, edad: Int) : Persona(nombre, edad), AccionPersona {
    override fun rol() {
        println("$nombre: Soy estudiante.")
    }

    override fun trabajar() {
        println("$nombre estudia para sus exámenes.")
    }
}

// Clase Profesor
class Profesor(nombre: String, edad: Int) : Persona(nombre, edad), AccionPersona {
    override fun rol() {
        println("$nombre: Soy profesor.")
    }

    override fun trabajar() {
        println("$nombre enseña en clase.")
    }
}

// Clase Institucion
class Institucion {
    private val personas = mutableListOf<Persona>()

    fun agregarPersona(persona: Persona) {
        personas.add(persona)
    }

    fun mostrarPersonas() {
        for (p in personas) {
            p.rol()
            if (p is AccionPersona) {
                p.trabajar()
            }
        }
    }
}
