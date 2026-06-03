## Tabla 1. Escenario 1: arreglo completamente desordenado

| Tamaño de muestra | Tiempo Inserción | Tiempo QuickSort | Algoritmo más rápido | Observación |
|---|---|---|---|---|
| 10.000 | 2214.2924 |22.9117  | Quicksort | es mas rapido porque al tener numeros ordenados nos ordena del menor al mayor |
| 50.000 |58626.5515  | 76.316 | Quicksort | este puede ser mas rapido para arreglos desordenados |
| 100.000 |344667.5287  |157.8712  | Quicksort |  |

## Tabla 2. Escenario 2: arreglo ordenado más una nueva persona

| Tamaño de muestra | Tiempo Inserción | Tiempo QuickSort | Algoritmo más rápido | Observación |
|---|---|---|---|---|
| 10.001 |  3.9273 |11.1378  | Insercion |trabaja mas rapido porque no hace comparaciones innecesarias  |
| 50.001 | 23.9264 | 119.4177 | insercion | ordena de manera eficiente   |
| 100.001 |  |  | insercion |  |

## Análisis requerido

Después de completar las tablas, se debe responder:

- ¿Qué algoritmo fue más rápido en el escenario desordenado?
QuickSort fue más rápido porque divide el arreglo en partes más pequeñas y las ordena eficientemente
- ¿Qué algoritmo fue más rápido en el escenario casi ordenado?
Inserción fue más rápido porque realiza muy pocos movimientos cuando los elementos ya están cerca de su posición correcta
- ¿El crecimiento del tamaño de muestra afectó por igual a los dos algoritmos?
No. A medida que aumentó el tamaño del arreglo, QuickSort mantuvo un buen rendimiento, mientras que Inserción se volvió mucho más lento
- ¿Por qué Inserción puede mejorar cuando el arreglo ya está casi ordenado?
orque necesita realizar muy pocas comparaciones y desplazamientos. La mayoría de los elementos ya están en su lugar correcto, por lo que el algoritmo termina rápidamente
- ¿Por qué QuickSort suele ser mejor cuando los datos están muy desordenados?
Porque divide el problema en subarreglos más pequeños y los ordena de forma eficiente. Su estrategia de partición le permite manejar grandes cantidades de datos desordenados mucho mejor que Inserción.
*Nota:* Los resultados, observaciones y análisis deben ser escritos por cada uno con base en su ejecución. No se permite presentar análisis generados por IA.

## Conclusiones

Se debe redactar al menos tres conclusiones propias. Las conclusiones deben estar relacionadas directamente con los tiempos obtenidos.

-Conclusión 1: QuickSort demostró ser el algoritmo de ordenamiento más eficiente cuando se trabajó con arreglos altamente desordenados, ya que logró procesar los datos en menor tiempo.
-Conclusión 2: El método de Inserción mostró un mejor rendimiento en arreglos que ya estaban casi ordenados, debido a que requirió menos comparaciones y movimientos de elementos.
-Conclusión 3: A medida que aumentó el tamaño del arreglo, la diferencia en los tiempos de ejecución entre ambos algoritmos se hizo más notable, variando según el nivel de ordenamiento inicial de los datos.

*Importante:* Las conclusiones no pueden ser generadas con IA. Deben reflejar su análisis a partir de los resultados reales de la práctica.
