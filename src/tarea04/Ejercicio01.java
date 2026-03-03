package tarea04;

/**
 * Ejercicio 01 - Inventario de dispositivos
 *
 * @author María José Baños Saldaña
 */
import java.util.Scanner;

public class Ejercicio01 {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes   
        final int COLUMNAS_INVENTARIO = 5;  // Número de columnas que almacenaremos en el inventario.

        // Declaramos las columnas como constantes.
        final int COL_CODIGO = 0;
        final int COL_NOMBRE = 1;
        final int COL_TIPO = 2;
        final int COL_ESTADO = 3;
        final int COL_PRECIO = 4;

        // Variables de entrada
        int numDispositivos; //Número de dispositivos introducidos por el usuario.
        String codDispositivo; //Código de dispositivo introducido por el usuario.
        String nombreDispositivo; //Nombre del dispositivo introducido por el usuario.
        String tipoDispositivo; //Tipo de dispositivo introducido por el usuario.
        String estadoDispositivo; // Estado del dispositivo introducido por el usuario.
        String precioDispositivo; //Precio dispositivo introducido por el usuario.
        int opcionUsuario; //Opción escogida por el usuario.
        String codigoABuscar; //Código introducido por el usuario para buscarlo en el inventario.

        // Variables de salida
        String[][] inventario; //Declaramos una matriz bidimensional donde almacenaremos los resultados.

        // Variables auxiliares
        boolean codigoRepetido; //Comprueba si el código de dispositivo está repetido o no.
        String patronCod = "DISP-[0-9]{4}"; //Patrón correspondiente al código del dispositivo.       
        String patronPrecio = "[0-9]+(\\.[0-9]+)?"; //Patrón que valida el precio introducido.

        // Clase Scanner para petición de datos de entrada  
        Scanner teclado = new Scanner(System.in);

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------  
        System.out.println("Ejercicio 1: Inventario de dispositivos");
        System.out.println("---------------------------------------\n");

        // Bucle do-while que pide al usuario que introduzca un número de dispositivos mientras este no sea un número positivos.
        do {
            System.out.print("¿Cuántos dispositivos desea registrar? ");
            numDispositivos = teclado.nextInt();
            teclado.nextLine(); // Limpiamos el buffer
        } while (numDispositivos <= 0);

        System.out.println(); // Salto de línea para mejorar la legibilidad del código en pantalla.

        // Inicializamos el array inventario para poder ir guardando los datos dados por el usuario.
        inventario = new String[numDispositivos][COLUMNAS_INVENTARIO];

        // Bucle for que recorre el número de dispositivos introducido por el usuario y pide una serie de datos por cada dispositivo.
        for (int i = 0; i < numDispositivos; i++) {

            System.out.printf("--- Dispositivo %d ---%n", i + 1);

            // Pedimos al usuario el código de dispositivo y lo validamos.
            do {
                codigoRepetido = false;
                System.out.print("Introduzca código (DISP-XXXX): ");
                codDispositivo = teclado.nextLine();

                if (!codDispositivo.matches(patronCod)) {
                    System.out.println("Error: Debes introducir un código válido."); // Mensaje de error si el código no coincide con el patrón.
                }

                // Comprobamos si el código está duplicado.
                for (int j = 0; j < i; j++) {
                    if (codDispositivo.equals(inventario[j][COL_CODIGO])) {
                        codigoRepetido = true;
                        System.out.println("Error: Código ya existente.");
                    }
                }
            } while (!codDispositivo.matches(patronCod) || codigoRepetido); // Continuaremos pidiendo un código mientras este no sea válido o ya esté repetido.

            // Pedimos al usuario el nombre del dispositivo.
            // Puesto que no se especifica ningún tipo de restricción para el nombre añadiremos como única condición que no sea una cadena vacía.
            do {
                System.out.print("Introduzca el nombre del dispositivo: ");
                nombreDispositivo = teclado.nextLine();

                if (nombreDispositivo.isBlank()) {
                    System.out.println("Error: Debes introducir un nombre válido."); // Mensaje de error si el nombre introducido no es válido.
                }
            } while (nombreDispositivo.isBlank()); // El bucle seguirá ejecutándose mientras el usuario no introduzca un nombre válido.

            // Pedimos al usuario el tipo de dispositivo que debe indicarse con una letra.
            // El bucle se repetirá mientras no se introduzca una letra válida.
            do {
                System.out.print("Tipo (O -> Ordenador / R -> Router / M -> Monitor / I -> Impresora): ");
                tipoDispositivo = teclado.nextLine().toUpperCase();
                if (!tipoDispositivo.equals("O") && !tipoDispositivo.equals("R") && !tipoDispositivo.equals("M") && !tipoDispositivo.equals("I")) {
                    System.out.println("Error: Debes introducir un tipo de dispositivo válido."); // Mensaje de error si la letra introducida no es válida.
                }
            } while (!tipoDispositivo.equals("O") && !tipoDispositivo.equals("R") && !tipoDispositivo.equals("M") && !tipoDispositivo.equals("I"));

            // Pedimos al usuario que introduzca un estado de dispositivo válido.
            // El bucle continúa ejecutándose mientras el usuario no introduzca una letra válida.
            do {
                System.out.print("Estado (D -> Disponible / R -> Reparación / V -> Vendido): ");
                estadoDispositivo = teclado.nextLine().toUpperCase();
                if (!estadoDispositivo.equals("D") && !estadoDispositivo.equals("R") && !estadoDispositivo.equals("V")) {
                    System.out.println("Error: Debes introducir un estado de dispositivo válido.");
                }
            } while (!estadoDispositivo.equals("D") && !estadoDispositivo.equals("R") && !estadoDispositivo.equals("V"));

            // Pedimos al usuario el precio del dispositivo y lo almacenamos como texto.
            // Para ello vamos a hacer uso de un patrón.
            do {
                System.out.print("Precio: ");
                precioDispositivo = teclado.nextLine();

                if (!precioDispositivo.matches(patronPrecio)) {
                    System.out.println("Error: Debes introducir un número válido.");
                }
            } while (!precioDispositivo.matches(patronPrecio));

            // Guardamos los datos introducidos por el usuario y validados en la matriz.
            inventario[i][COL_CODIGO] = codDispositivo;
            inventario[i][COL_NOMBRE] = nombreDispositivo;
            inventario[i][COL_TIPO] = tipoDispositivo;
            inventario[i][COL_ESTADO] = estadoDispositivo;
            inventario[i][COL_PRECIO] = precioDispositivo;

            System.out.println(); // Salto de línea para mejorar la legibilidad de los resultados en pantalla.
        }

        //----------------------------------------------
        //                 Procesamiento 
        //----------------------------------------------
        //----------------------------------------------
        //              Salida de resultados 
        //----------------------------------------------
        // En este programa, los bloques de procesamiento y salida de resultados se integran dentro del menú.
        // Menú de opciones que continúa pidiéndole al usuario un número mientras este no se corresponda con ninguna de las opciones dadas.
        do {
            System.out.println("-- Menú de opciones --");
            System.out.println("1. Mostrar el inventario completo.");
            System.out.println("2. Buscar dispositivos por código.");
            System.out.println("3. Salir.");
            System.out.println(); //Salto de línea

            // ENTRADA DE DATOS
            // El usuario introduce la opción deseada.
            System.out.print("Seleccione una opción: ");
            opcionUsuario = teclado.nextInt();
            teclado.nextLine(); // Limpiamos el buffer

            // PROCESAMIENTO
            // Procesamos la opción escogida por el usuario mediante un bloque switch
            switch (opcionUsuario) {
                case 1:
                    // ENTRADA DE DATOS
                    // Mostramos por pantalla los nombres de cada columna de la tabla para empezar a crear su estructura.
                    System.out.println("\n-- INVENTARIO COMPLETO --\n");
                    // Utilizamos un printf para darle formato y espaciado al texto.
                    System.out.printf("%-12s  |  %-20s  |  %-4s  |  %-6s  |  %-10s%n", "CÓDIGO", "NOMBRE", "TIPO", "ESTADO", "PRECIO");
                    System.out.println("----------------------------------------------------------------------------------");

                    // PROCESAMIENTO
                    // Recorremos el array inventario para mostrar su contenido por pantalla.
                    for (int i = 0; i < inventario.length; i++) {

                        // Convertimos el precio a decimal (Double) y lo almacenamos en una nueva variable.
                        double precio = Double.parseDouble(inventario[i][COL_PRECIO]);
                        // Formateamos el precio para que el símbolo de euro salga alineado con el precio.
                        String precioFormateado = String.format("%.1f €", precio);

                        // SALIDA DE RESULTADOS
                        // Imprimimos los datos del array inventario en forma de tabla mediante un printf.                      
                        System.out.printf("%-12s  |  %-20s  |  %-4s  |  %-6s  |  %-10s%n", inventario[i][COL_CODIGO], inventario[i][COL_NOMBRE], inventario[i][COL_TIPO], inventario[i][COL_ESTADO], precioFormateado);
                    }
                    break;
                case 2:
                    // ENTRADA DE DATOS
                    // El usuario introduce el código del dispositivo cuyo precio desea consultar.
                    System.out.print("Introduzca el código de dispositivo a buscar su precio (DISP-XXXX): ");
                    codigoABuscar = teclado.nextLine();

                    // PROCESAMIENTO
                    // Variable booleana que indica si el código ha sido encontrado en el inventario.
                    boolean encontrado = false;

                    // Recorremos el array inventario para buscar el código introducido.
                    for (int i = 0; i < inventario.length; i++) {

                        // Si encontramos el código introducido en el array
                        if (codigoABuscar.equals(inventario[i][COL_CODIGO])) {

                            // SALIDA DE RESULTADOS
                            // Pasamos el precio de String a Double (decimal) y lo mostramos por pantalla.
                            double precio = Double.parseDouble(inventario[i][COL_PRECIO]);
                            System.out.printf("Precio: %.1f €%n", precio);
                            encontrado = true;
                            break; // Paramos el bucle porque no es necesario seguir buscando.
                        }
                    }
                    // Si no encontramos el código introducido por el usuario en el array, lanzamos un mensaje de error por pantalla.
                    if (!encontrado) {
                        System.out.println("\nError: No existe ningún dispositivo con ese código.");
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Error: Opción no válida. Por favor, elige una opción correcta.");
                    break;
            }
            System.out.println(); // Salto de línea para mejorar la legibilidad del código en pantalla

        } while (opcionUsuario != 3);

    }
}
