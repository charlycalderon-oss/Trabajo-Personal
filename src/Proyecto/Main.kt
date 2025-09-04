package proyecto

fun main() {
    val institucion = Institucion()

    val profe = Profesor("Carlos", 40)
    val estudiante = Estudiante("Ana", 20)

    institucion.agregarPersona(profe)
    institucion.agregarPersona(estudiante)

    institucion.mostrarPersonas()
}
