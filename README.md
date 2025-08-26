
# 📖 The Little Prince - Procesamiento de Texto en Java

Este proyecto en **Java** implementa un procesamiento de texto basado en un fragmento de *El Principito* de Antoine de Saint-Exupéry.  
El programa utiliza **expresiones regulares**, estructuras de datos y manejo de excepciones para analizar palabras, calcular frecuencias y realizar consultas estadísticas.

---

## 🚀 Características principales

1. **Procesamiento del texto con Regex**
   - Limpieza del texto: elimina caracteres especiales, comillas y signos de puntuación.
   - Validación: si el texto está vacío, se lanza `IllegalArgumentException`.

2. **Mapa de frecuencias**
   - Construcción de un `HashMap<String, Integer>` con la frecuencia de cada palabra.
   - Uso de **Streams** para poblar y ordenar datos.

3. **Estadísticas y consultas**
   - `mapearFrecuencias(ArrayList<String>)`: retorna un mapa de frecuencias.
   - `mostrarTop(HashMap<String, Integer>, int)`: muestra las *N* palabras más frecuentes.
   - `longitudPromedio(ArrayList<String>)`: calcula la longitud promedio de las palabras.

4. **Consultas adicionales**
   - Cantidad de palabras distintas en el texto.
   - Búsqueda de frecuencia de una palabra ingresada por el usuario.
   - Cantidad de frases en el texto.
   - Porcentaje de aparición de la palabra más frecuente frente al total.

5. **Manejo de excepciones**
   - `IllegalArgumentException` → Texto vacío.
   - `NullPointerException` → Procesamiento de lista nula.
   - `InputMismatchException` → Entrada de usuario inválida.
   - Manejo global de excepciones con mensajes amigables.

---

## 📂 Estructura del proyecto

```

📦 TheLittlePrince
┣ 📜 TheLittlePrince.java
┣ 📂 misUtilidades
┃ ┣ 📜 ColoresConsola.java   # Utilidad para imprimir con colores en consola
┃ ┗ 📜 ValidadorEntrada.java # Validación de entradas del usuario
┗ 📜 README.md

````
---

## 🎨 Extras

* Impresión de **arte ASCII** y frases célebres de *El Principito*.
* Uso de utilidades personalizadas (`ColoresConsola`, `ValidadorEntrada`) para mejorar la experiencia en consola.



## 😼 Reflexiones del curso 
Personalmente, nunca había trabajado con Java, este curso me ayudó a aprender la sintaxis de Java, su manejo de la memoria, me ayudó a aprender más al respecto de excepciones y de estructuras de datos
y me permitió conocer más al respecto de la creación de aplicaciones de escritorio
