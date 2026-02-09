# Informe Tecnico de Algoritmos y Estructura de Datos

Este documento detalla la implementación, el análisis de complejidad y los resultados de las actividades de búsqueda, ordenamiento y optimización algorítmica desarrolladas en el lenguaje de programación Java.

## 1. Descripcion del Proyecto

El proyecto se divide en dos secciones principales:
1.  **Analisis de busqueda y ordenamiento:** Procesamiento de una matriz de un millon de elementos (1000x1000) utilizando diversos algoritmos para comparar su eficiencia temporal.
2.  **Problema de optimizacion (Suma de Pares):** Demostración práctica de cómo una solución optimizada reduce drásticamente el tiempo de ejecución en comparación con una solución genérica de fuerza bruta.

## 2. Requisitos del Sistema

*   Java Development Kit (JDK) 8 o superior.
*   IDE de Java (IntelliJ IDEA, Eclipse, NetBeans) o compilador de línea de comandos (javac).

## 3. Actividad 1: Procesamiento de Matriz 1000x1000

### 3.1. Generacion de Datos
Se genera una matriz bidimensional de 1000x1000 con numeros aleatorios en el rango de -10,000 a 10,000. Para facilitar el procesamiento de los algoritmos de ordenamiento, la matriz se aplana a un arreglo unidimensional de 1,000,000 de elementos.

### 3.2. Algoritmos de Busqueda
Se busca un valor x y su opuesto -x evaluando los siguientes metodos:

*   **Busqueda Secuencial:** Complejidad O(n). Recorre el arreglo elemento por elemento. Es el unico que no requiere datos ordenados.
*   **Busqueda Binaria:** Complejidad O(log n). Divide el espacio de busqueda a la mitad en cada iteracion. Requiere ordenamiento previo.
*   **Busqueda por Interpolacion:** Complejidad O(log(log n)). Estima la posicion del valor basandose en la distribucion uniforme de los datos. Es mas eficiente que la binaria en arreglos con distribuciones lineales.

### 3.3. Algoritmos de Ordenamiento
Debido a la alta carga computacional de los algoritmos quadraticos sobre un millon de datos, se aplican las siguientes estrategias:

*   **Muestra Reducida (20,000 elementos):**
    *   **Bubble Sort:** Compara pares adyacentes. Eficiencia baja.
    *   **Insertion Sort:** Construye el arreglo final un elemento a la vez. Eficiente solo en arreglos pequeños o casi ordenados.
*   **Muestra Completa (1,000,000 elementos):**
    *   **Merge Sort:** O(n log n). Algoritmo basado en divide y venceras.
    *   **Shell Sort:** O(n^1.5) aprox. Mejora del insertion sort mediante comparaciones a distancia.
    *   **Counting Sort:** O(n + k). Algoritmo no comparativo que utiliza un arreglo de conteo.
    *   **Radix Sort:** O(nk). Ordena procesando digitos individuales.

## 4. Actividad 2: Problema de Suma de Pares (Two Sum)

### 4.1. Enunciado del Problema
Dado un arreglo de N numeros enteros y un valor objetivo S, determinar si existen dos elementos en el arreglo cuya suma sea exactamente igual a S.

### 4.2. Soluciones Implementadas
*   **Solucion Generica (Fuerza Bruta):** Utiliza dos bucles anidados para comparar cada par posible. Su complejidad es O(N^2).
*   **Solucion Optimizada:** Primero ordena el arreglo O(N log N) y luego utiliza la tecnica de dos punteros (uno al inicio y otro al final) para encontrar el par en un solo recorrido O(N).

### 4.3. Medicion de Complejidad y Eficiencia
Para evidenciar la diferencia, se configuro un escenario de peor caso (target inalcanzable), forzando a los algoritmos a completar todos sus ciclos:

| Algoritmo | Complejidad Temporal | Complejidad Espacial | Rendimiento (N=100,000) |
| :--- | :--- | :--- | :--- |
| Fuerza Bruta | O(N^2) | O(1) | Muy Bajo (Segundos/Minutos) |
| Optimizado | O(N log N) | O(1) o O(N) | Muy Alto (Milisegundos) |

## 5. Instrucciones de Ejecucion

1.  Compile el archivo principal:
    `javac TareaAlgoritmos.java`
2.  Ejecute el programa:
    `java TareaAlgoritmos`
3.  Navegue por el menu interactivo ingresando el numero de la opcion deseada.

## 6. Especificaciones del Hardware de Prueba

Para la validacion de los tiempos de ejecucion presentados en los resultados, se utilizo un equipo con las siguientes caracteristicas:

*   **Sistema Operativo:** Windows 11 
*   **Procesador:** Intel Core i7 12th Gen
*   **Memoria RAM:** 16 GB
*   **Entorno de Ejecucion:** Java OpenJDK 17

## 7. Conclusiones
La implementacion demuestra que la seleccion del algoritmo adecuado es critica para el manejo de grandes volumenes de datos. Mientras que los algoritmos de complejidad O(N^2) son aceptables para muestras pequeñas, resultan inviables para sistemas que procesan millones de registros, donde los enfoques de complejidad lineal o logaritmica garantizan la estabilidad del sistema.