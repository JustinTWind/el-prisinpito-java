import misUtilidades.ColoresConsola;
import misUtilidades.ValidadorEntrada;

import java.util.*;

public class TheLittlePrince {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /*
                Ejercicio 3 – Nivel Avanzado
        String texto = "Cuando yo tenía seis años vi en un libro una magnífica lámina.
        Representaba una serpiente boa que se tragaba a una fiera.
        En el libro se decía: "Las boas tragan a sus presas enteras, sin masticarlas.
        Después ya no pueden moverse y duermen durante los seis meses de su digestión".
        Reflexioné mucho entonces sobre las aventuras de la selva y, a mi vez, logré
        trazar con un lápiz de colores mi primer dibujo.
        Era una obra maestra que representaba una serpiente boa digiriendo un elefante.
        Mostré mi obra a las personas mayores y les pregunté si mi dibujo les asustaba.
        Me respondieron: "¿Por qué habría de asustar un sombrero?".
        Mi dibujo no representaba un sombrero.
        Representaba una serpiente boa que digiere un elefante.
        Es necesario explicar a los adultos muchas cosas, porque nunca comprenden nada por sí
        mismos."

        1. Procesamiento del texto con expresiones regulares
        Usar Regex para limpiar el texto, eliminando caracteres especiales, comillas y signos de
        puntuación, dejando solo letras y espacios.
        Separar las palabras y guardarlas en un ArrayList<String>.
        Validar que el texto no esté vacío. Si está vacío o solo contiene espacios, lanzar
        IllegalArgumentException.

        2. Construcción de un mapa de frecuencias
        Crear un HashMap<String, Integer> donde la clave sea la palabra y el valor la cantidad de
        veces que aparece.
        Usar un ciclo o Streams para poblar el mapa.

        3. Estadísticas y consultas con funciones
        Implementar al menos tres funciones:
        HashMap<String, Integer> mapearFrecuencias(ArrayList<String> palabras)
        Retorna un mapa con la frecuencia de cada palabra.
        void mostrarTop(HashMap<String, Integer> mapa, int n)
        Muestra las n palabras más frecuentes, usando Streams para ordenar.
        double longitudPromedio(ArrayList<String> palabras)
        Calcula y retorna la longitud promedio de las palabras.

        4. Consultas adicionales
        Mostrar cuántas palabras distintas hay en el texto.
        Preguntar al usuario una palabra (ejemplo: elefante, sombrero, adultos) y contar cuántas
        veces aparece en el texto.
        Mostrar cuántas frases hay en el texto (usar Regex para dividir por “.”).
        Calcular el porcentaje de aparición de la palabra más frecuente frente al total.

        5. Manejo de excepciones obligatorio
        IllegalArgumentException → si el texto está vacío.
        InputMismatchException → si el usuario ingresa datos inválidos en la búsqueda.
        NullPointerException → si se intenta procesar una lista nula (capturar y manejar).
        Manejo global de excepciones con un try-catch que muestre un mensaje amigable en caso de
        error inesperado.

         */


        System.out.println( ColoresConsola.TEXTO_AMARILLO + "..........::.......................................................................................-\n" +
                "..................................................................................:................-\n" +
                "................................................................................:+=-++=*:=:........-\n" +
                "...............................................................................:+--::::::--=:......-\n" +
                "..............................................................................:%#-:::::::::-=:.....-\n" +
                "..............................................................................===#+=--:::::-+:.....-\n" +
                "..............................................................................:+=----==++-:-++:....-\n" +
                "...............................................................................=--=-----=+#*=......-\n" +
                "...............................................................................=+=*-++---=+:.......-\n" +
                "...............................................................................==---===--=:........-\n" +
                "...............................................................................:+-*=====:..........-\n" +
                ".................................................................................=-==--+...........-\n" +
                "...............................................................................+==#%@%#+:..........-\n" +
                "..............................................................................:*==*+=++===+:.......-\n" +
                "..............................................................................-*=*++*++====*+......-\n" +
                "..............................................................................*++***++=+*++=++:....-\n" +
                "..........::..........................-:-::...................................=*=%*#+==+#*###%-....-\n" +
                "...........:-:.......................:-:::-:...................................+-%+**+++*+----.....-\n" +
                ".............:-:....................-==-----..................................:+-@@%++++*+---:.....-\n" +
                ".............::::......................:-:....................................:+=++##%@###--=......-\n" +
                "..............:=:.............................................................-+*======+@=---......-\n" +
                "................:-:...........................................................:**=======#--=:......-\n" +
                "..................:=:..........................................................+*=======*---.......-\n" +
                "....................--.........................................................=+===++=+=-=:.......-\n" +
                ".....................:-:.......................................................*++=+==%+--*-.......-\n" +
                "......................::-.....................................................:#+++*==+*+=+=.......-\n" +
                ".............:-.......:-:-....................................................++++**======++......:=\n" +
                "..............:=::.....:=+:..................................................:++++*+=====+=*:.....:=\n" +
                "................:+=:.....:*-:...............................................:=++++*+===+===*-.....:=\n" +
                "...................==:....:-=:....=-::-:.......................:+:..........:*++++*+==++====+.....-=\n" +
                ".....................-=::::::+:..-::::::-....................-+==+:........:%+++++*+===+=+==*:...=--\n" +
                ".......................:+=:::-=:.--::::--....................-**=-.........:#@*+++#+=+++++==+-:::#:-\n" +
                "..........................:=::-=:.-=---:.......................::=:......:*@@#*+**%++++==++++*++%*=*\n" +
                "...........................:=::::-:...............................=--*++=========+#**+++++++*#+=++=*\n" +
                ".............................--::::-:..........................:=+**+++===========++#@@@+++**+==+==*\n" +
                "..............................:+-:::-:.....................:-++++++++==============+@#+++++++++=+=+*\n" +
                "................................--:::-:..................-+++++++++++==============+++++++++++=++++*\n" +
                ".................................-=-::--..............-=+*#**+++++++++====+=+===+++++++++++++++=+==*\n" +
                "....................................=-::-..........:+**@@*+++++++++++++++=+++=++++++++=++===+++==+=*\n" +
                "......................................--=**=:...-=+#*++++++++++++++++++++++++++=+++++=++==+++======*\n" +
                "........................................=*===*%=====++*#+++++++++++++++++===++==++++======+========*\n" +
                "........................................++====+**+++#+++++++++++++++++++++++=+=++==================*\n" +
                ".......................................-*+========++++++++++++++++++++++=+=+==+====================+\n" +
                "...............=:......................=*+====++++#++++++++++++++++++++============================+\n" +
                "...............==::-:.................:*%*=======+++++++++++++++++++++==============+==============+\n" +
                "..............:-::+-:.................:%++==+#+====+++++++++++++++++++=============================+\n" +
                "..............:::-:..................:+*%+=+++++==+=+++++++++++++++++==============================+\n" +
                "..................................::-*#*++%+====+==++++++++++++++++================================+\n" +
                "...................................=**#++++++====+++++++++++++++===================================+\n" +
                "..................................:**++++==+++++==+++++++++++======================================+\n" +
                "..................................***++++++++++++++++==+++=========================================+\n" +
                "................................:+***+++++++++++++++++++============+========#*+#+++===============+\n" +
                "................................=***#**++++++++++++++++++=====================%##+==++=============+\n" +
                "...............................+#*******++++++++++++++++====================%#%+++=================+\n" +
                "..............................+##********+***+++++++++++++=========================================+\n" +
                ".............................:**********++*++++++++++++++==========================================+\n" +
                ".............................+************++++++++++++++++=========================================+\n" +
                "............................-#*++**********++++++++++++============================================+\n" +
                "...........................:+*++++***********++++++++==============================================+");

        System.out.println("\n  (¯`·¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´·´¯)\n" +
                "  ( \\                                                                                   / )\n" +
                "   ( ) " + ColoresConsola.TEXTO_ROJO + "Is the time you have wasted for your rose that makes your rose so important ..."+ ColoresConsola.TEXTO_AMARILLO +" ( ) \n" +
                "    (/                                                                                 \\)  \n" +
                "     (.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸.·´¯`·.¸¸)   \n" + ColoresConsola.COLOR_RESET);


        String texto = """
                        Cuando yo tenía seis años vi en un libro una magnífica lámina.
                        Representaba una serpiente boa que se tragaba a una fiera.
                        En el libro se decía: "Las boas tragan a sus presas enteras, sin masticarlas.
                        Después ya no pueden moverse y duermen durante los seis meses de su digestión".
                        Reflexioné mucho entonces sobre las aventuras de la selva y, a mi vez, logré
                        trazar con un lápiz de colores mi primer dibujo.
                        Era una obra maestra que representaba una serpiente boa digiriendo un elefante.
                        Mostré mi obra a las personas mayores y les pregunté si mi dibujo les asustaba.
                        Me respondieron: "¿Por qué habría de asustar un sombrero?".
                        Mi dibujo no representaba un sombrero.
                        Representaba una serpiente boa que digiere un elefante.
                        Es necesario explicar a los adultos muchas cosas, porque nunca comprenden nada por sí
                        mismos.""";


        // Rojo ||  1. Procesamiento del texto con expresiones regulares (Regex)
        // Limpiar el texto, eliminando caracteres especiales, comillas y signos de puntuación
        // dejando solo letras y espacios.
        // Validar que el texto no esté vacío. Si está vacío o solo contiene espacios, lanzar
        // IllegalArgumentException.

        try {
            if (texto == null || texto.trim().isEmpty()) {
                throw new IllegalArgumentException("El texto no puede estar vacío o solo contener espacios ✖");
            }

        } catch(IllegalArgumentException e){
            System.out.println(ColoresConsola.TEXTO_ROJO + "✖ Error: " + e.getMessage() + ColoresConsola.COLOR_RESET);
        }

        ArrayList<String> principitos = new ArrayList<>(Arrays.asList(limpiarTexto(texto).toLowerCase().split(" ")));

        // Rojo ||  2. Construcción de un mapa de frecuencias
        // Crear un HashMap<String, Integer> donde la clave sea la palabra y el valor la cantidad de
        // veces que aparece.
        // Usar un ciclo o Streams para poblar el mapa.

        HashMap<String, Integer> mapaFrecuencias = new HashMap<>();

        try {
            if (principitos == null || principitos.isEmpty()) {
                throw new NullPointerException("La lista de palabras no puede ser nula ✖");
            }
        } catch (NullPointerException e) {
            System.out.println(ColoresConsola.TEXTO_ROJO + "✖ Error: " + e.getMessage() + ColoresConsola.COLOR_RESET);
        }

        mapaFrecuencias = mapearFrecuencias(principitos);

        // Mapa de frecuencias completo en cuestión

        /*
        System.out.println( ColoresConsola.TEXTO_AMARILLO +  "﹌﹌﹌﹌﹌﹌ MAPA DE FRECUENCIAS ﹌﹌﹌﹌﹌﹌ \n" + ColoresConsola.TEXTO_CIAN);
        mapaFrecuencias.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())  // Ordenar por frecuencia descendente
                .forEach(entry -> System.out.printf("%-15s: %d veces%n", entry.getKey(), entry.getValue()) // Imprimir con formato
                );
        */

        // Rojo || 3. Llamado a las estadísticas y consultas con funciones

        // ingresar n para el top de palabras más frecuentes

        /*
        System.out.print( ColoresConsola.TEXTO_AMARILLO +  "\n﹌﹌﹌﹌﹌﹌ TOP N PALABRAS MÁS FRECUENTES ﹌﹌﹌﹌﹌﹌ \n" + ColoresConsola.TEXTO_CIAN +
                "Ingrese el número de palabras más frecuentes que desea ver: " + ColoresConsola.COLOR_RESET);
        int n = ValidadorEntrada.leerEntero(scanner);
        scanner.nextLine(); // limpiar buffer
        mostrarTop(mapaFrecuencias, n);
        */

        // System.out.println( ColoresConsola.TEXTO_AMARILLO +  "\nLa longitud promedio de las palabras es de: " + Math.round(longitudPromedio(principitos)));

        // Rojo || 4. Consultas adicionales (la ñapa pss 👍)

        System.out.println( ColoresConsola.TEXTO_AMARILLO +  "\n﹌﹌﹌﹌﹌﹌ CONSULTAS ADICIONALES ﹌﹌﹌﹌﹌﹌ \n" + ColoresConsola.TEXTO_CIAN);
        System.out.println( ColoresConsola.TEXTO_AMARILLO +  "1. Cantidad de palabras distintas en el texto: " + ColoresConsola.TEXTO_CIAN + mapaFrecuencias.size() + ColoresConsola.COLOR_RESET);

        System.out.print( ColoresConsola.TEXTO_AMARILLO +  "2. Ingrese una palabra para buscar su frecuencia: " + ColoresConsola.TEXTO_CIAN);
        String palabraBusqueda = ValidadorEntrada.ComprobarVacio(scanner);
        System.out.println( ColoresConsola.TEXTO_AMARILLO +  " 🌟 La palabra '" + ColoresConsola.TEXTO_CIAN + palabraBusqueda + ColoresConsola.TEXTO_AMARILLO + "' aparece " +
                ColoresConsola.TEXTO_CIAN + mapaFrecuencias.getOrDefault(palabraBusqueda.toLowerCase(), 0) + ColoresConsola.TEXTO_AMARILLO + " veces." + ColoresConsola.COLOR_RESET);

        System.out.println( ColoresConsola.TEXTO_AMARILLO +  "3. Cantidad de frases en el texto: " + ColoresConsola.TEXTO_CIAN + texto.split("\\.").length + ColoresConsola.COLOR_RESET);

        System.out.println( ColoresConsola.TEXTO_AMARILLO +  "4. Porcentaje de aparición de la palabra más frecuente frente al total: " + ColoresConsola.TEXTO_CIAN +
                String.format("%.2f", (mapaFrecuencias.values().stream().max(Integer::compareTo).orElse(0) * 100.0) / principitos.size()) + "%" + ColoresConsola.COLOR_RESET
            );

    }

    // Rojo ||  3. Estadísticas y consultas con funciones

    // Función que retorna un mapa con la frecuencia de cada palabra
    public static HashMap<String, Integer> mapearFrecuencias(ArrayList<String> palabras) {
        HashMap<String, Integer> mapa = new HashMap<>();
        palabras.stream()
                .forEach(palabra -> mapa.merge(palabra, 1, Integer::sum));
        return mapa;
    }

    // Función que muestra las n palabras más frecuentes, usando Streams para ordenar
    public static void mostrarTop(HashMap<String, Integer> mapa, int n) {
        System.out.println( ColoresConsola.TEXTO_AMARILLO +  "\n﹌﹌﹌﹌﹌﹌ TOP " + n + " PALABRAS MÁS FRECUENTES ﹌﹌﹌﹌﹌﹌ \n" + ColoresConsola.TEXTO_CIAN);
        mapa.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(n)
                .forEach(entry -> System.out.printf("%-15s: %d veces%n", entry.getKey(), entry.getValue())
                );
    }

    // Función que calcula y retorna la longitud promedio de las palabras
    public static double longitudPromedio(ArrayList<String> palabras) {
        return palabras.stream()
                .mapToInt(String::length)
                .average()
                .orElse(0.0);
    }

    // Rojo ||  1. Función para limpiar el texto usando Regex
    public static String limpiarTexto(String texto) {
        return texto.replaceAll("[^a-zA-Z\\s]", "")     // Solo letras y espacios sin contar caracteres especiales, si se quisieran contar, se usaría [^\\p{L}\\s]
                .replaceAll("\\s+", " ")                // Espacios múltiples a uno solo
                .trim();                                                // Eliminar espacios al inicio/final
    }

}
