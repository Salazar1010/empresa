![img.png](img.png)
Aqui se estan filtrando las personas mayores a 30 años, usando .filter {} para obtener solo los objetos que cumplen una condición.
![img_1.png](img_1.png)
Agrupa los empleados por departamento, y para cada grupo, imprime el nombre del departamento y los empleados que pertenecen a el.
![img_2.png](img_2.png)
Agrupa los empleados por departamento, luego iteramos sobre el Map que devuelve groupBy, después para cada grupo, usamos map { it.salario } para sacar los salarios y por ultimo usamos 2 funciones extras las cuales una es el "average" el cual al sacar un promedio de un numero(se asegura de devolver un double al resultado), y la otra funcion se encarga de soltar 2 o mas decimales despues del resultado.
![img_3.png](img_3.png)
Aqui declara un mapa llamado cambio donde la clave es String, y el valor es Int. Como por el momento no realizaremos cambios, se usa el mapOf para que sea inmutable.