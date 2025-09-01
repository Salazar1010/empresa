fun main() {

    class Empleado(val nombre: String, var edad: Int, var salario: Int, val departamento: String)

    val empleados = mutableListOf(
        Empleado("Juan Ramirez", 28, 1950000, "Marketing"),
        Empleado("Ana Henao", 25, 1550000, "Produccion"),
        Empleado("Camilo Salazar", 42, 1950000, "Marketing"),
        Empleado("Dylan Garzon", 24, 1655000, "Recursos Humanos"),
        Empleado("Victor Garcia", 36, 3000000, "Administracion")
    )

    /* val mayores = empleados.filter { it.edad > 30 }

    println("Empleados mayores de 30 años:")
    for (empleado in mayores) {
        println("${empleado.nombre}, Edad: ${empleado.edad}, Salario: ${empleado.salario}, Departamento: ${empleado.departamento}")
    }
    */

    /* val agrupados = empleados.groupBy { it.departamento }
    for ((departamento, listaEmpleados) in agrupados) {
        println("Departamento: $departamento")
        for (empleado in listaEmpleados) {
            println("${empleado.nombre}, Edad: ${empleado.edad}, Salario: ${empleado.salario}")
        }
        println()
    }
    */

    /* val salarioPromedio = empleados.groupBy { it.departamento}

    for ((departamento, empleados) in salarioPromedio) {
        val salarios = empleados.map { it.salario}
        val promedio = salarios.average()
        println("Departamento: $departamento, Promedio: ${"%.2f".format(promedio)}")
    }
     */

    val cambio: Map<String, Int> = mapOf(
        "Juan Ramirez" to 1950000,
        "Ana Henao" to 1550000,
        "Camilo Salazar" to 1950000,
        "Dylan Garzon" to 1655000,
        "Victor Garcia" to 3000000
    )
    println(cambio)
}