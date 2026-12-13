/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package musica;

import java.util.Scanner;

/**
 * <h2>Plataforma de Gestion Musical </h2>
 * <p>Clase principal que gestiona un catálogo de canciones, 
 * sus duraciones y el análisis estadístico de sus 
 * reproducciones semanales.</p>
 * 
 * <h3>Caracteristicas Princales</h3>
 * <ul>
 *  <li>Cálculo automatizado de tarifas con impuestos.</li>
 * <li>Clasificación de popularidad mediante análisis de matriz semanal.</li>
 * <li>Búsqueda lineal insensible a mayúsculas.</li>
 * </ul>
 * 
 * 
 * @author Oscar Andrade
 * @since 12/12/26
 */
public class Musica {

    /**
     * Punto de entrada principal de la aplicación. 
     * Inicializa los arreglos de datos musicales y 
     * ejecuta el ciclo interactivo del menú de usuario.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nombrePlataforma = "SoundWave Studio";
        int maxCanciones = 5;
        double precioBaseSuscripcion = 9.99;
        boolean sistemaActivo = true;

        String[] canciones = {"Bohemian Rhapsody", "Blinding Lights", "Hotel California", "Shape of You", "Smells Like Teen Spirit"};
        double[] duraciones = {5.55, 3.20, 6.30, 3.53, 5.01};

        int[][] reproduccionesSemanales = {
            {120, 150, 90, 200, 310, 400, 380},
            {500, 480, 510, 490, 600, 750, 720},
            {80, 95, 110, 105, 140, 180, 165},
            {300, 320, 310, 290, 410, 500, 480},
            {210, 190, 230, 250, 290, 340, 330}
        };

        mostrarBannerBienvenida();
        double tarifaFinal = calcularTarifaInicial(precioBaseSuscripcion, 0.15);
        System.out.println("Plataforma: " + nombrePlataforma + " | Tarifa con impuesto: $" + tarifaFinal);

        int opcion = 0;

        do {
            mostrarMenuPrincipal();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    listarCatalogo(canciones, duraciones);
                    break;
                case 2:
                    double totalMinutos = calcularDuracionTotal(duraciones);
                    System.out.println("Duración total de la playlist: " + totalMinutos + " minutos.");
                    break;
                case 3:
                    System.out.print("Ingrese el índice de la canción (0 a " + (maxCanciones - 1) + "): ");
                    int indice = scanner.nextInt();
                    if (indice >= 0 && indice < maxCanciones) {
                        evaluarPopularidad(canciones[indice], reproduccionesSemanales[indice]);
                    } else {
                        System.out.println("Índice fuera de rango.");
                    }
                    break;
                case 4:
                    mostrarMatrizReproducciones(canciones, reproduccionesSemanales);
                    break;
                case 5:
                    int mejorIndice = obtenerCancionMasEscuchada(reproduccionesSemanales);
                    System.out.println("El éxito de la semana es: " + canciones[mejorIndice]);
                    break;
                case 6:
                    System.out.print("Ingrese el nombre de la canción a buscar: ");
                    String busqueda = scanner.nextLine();
                    int pos = buscarCancion(canciones, busqueda);
                    if (pos != -1) {
                        System.out.println("Canción encontrada en la posición " + pos + " con duración de " + duraciones[pos] + " min.");
                    } else {
                        System.out.println("La canción no existe en el catálogo.");
                    }
                    break;
                case 7:
                    sistemaActivo = false;
                    despedidaUsuario(nombrePlataforma);
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
                    break;
            }
        } while (sistemaActivo);

        
    }

    /**
     * Imprime en consola el encabezado visual de bienvenida 
     * del sistema musical.
    */
    public static void mostrarBannerBienvenida() {
        System.out.println("==========================================");
        System.out.println("     SISTEMA DE GESTIÓN MUSICAL v1.0      ");
        System.out.println("==========================================");
    }

    /**
     * Muestra en consola las opciones numéricas disponibles 
     * para interactuar con el catálogo y las estadísticas.
    */
    public static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ DE OPCIONES ---");
        System.out.println("1. Ver catálogo de canciones");
        System.out.println("2. Calcular duración total de la playlist");
        System.out.println("3. Evaluar popularidad de una canción");
        System.out.println("4. Ver tabla de reproducciones semanales");
        System.out.println("5. Obtener la canción más escuchada");
        System.out.println("6. Buscar canción por nombre");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * * Recorre y muestra en consola el listado numerado de 
     * canciones junto con su respectiva duración en minutos.
     *
     * @param titulos Arreglo unidimensional con los nombres de las canciones.
     * @param tiempos Arreglo unidimensional con las duraciones correspondientes.
    */
    public static void listarCatalogo(String[] titulos, double[] tiempos) {
        System.out.println("\n--- CATÁLOGO DISPONIBLE ---");
        for (int i = 0; i < titulos.length; i++) {
            System.out.println(i + ". " + titulos[i] + " (" + tiempos[i] + " min)");
        }
    }

    /**
     * Suma las reproducciones diarias de una canción 
     * específica y clasifica su nivel de popularidad 
     * utilizando estructuras condicionales anidadas.
     *
     * @param titulo           Nombre de la canción a evaluar.
     * @param reproduccionesDia Arreglo unidimensional con las reproducciones de lunes a domingo.
     */
    public static void evaluarPopularidad(String titulo, int[] reproduccionesDia) {
        int suma = 0;
        int i = 0;
        while (i < reproduccionesDia.length) {
            suma += reproduccionesDia[i];
            i++;
        }

        System.out.println("\nAnálisis de: " + titulo + " | Total semanal: " + suma);

        if (suma >= 2000) {
            if (reproduccionesDia[5] > 600 || reproduccionesDia[6] > 600) {
                System.out.println("Clasificación: HIT VIRAL DE FIN DE SEMANA.");
            } else {
                System.out.println("Clasificación: ÉXITO CONSTANTE.");
            }
        } else if (suma >= 1000) {
            System.out.println("Clasificación: POPULARIDAD MEDIA.");
        } else {
            System.out.println("Clasificación: PISTA UNDERGROUND / EMERGENTE.");
        }
    }

    /**
     * Imprime en formato tabular la matriz bidimensional de 
     * reproducciones, alineando cada canción con sus 
     * métricas diarias de lunes a domingo.
     *
     * @param titulos Arreglo unidimensional con los nombres de las canciones.
     * @param matriz  Arreglo bidimensional donde las filas son canciones y las columnas días.
     */
    public static void mostrarMatrizReproducciones(String[] titulos, int[][] matriz) {
        System.out.println("\n--- REPRODUCCIONES POR DÍA (LUN A DOM) ---");
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(titulos[i] + ":\t");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    /**
     * Muestra un mensaje personalizado de cierre al 
     * finalizar la ejecución del programa.
     *
     * @param plataforma Nombre comercial de la plataforma musical.
     */
   
    public static void despedidaUsuario(String plataforma) {
        System.out.println("Gracias por usar " + plataforma + ". ¡Sigue disfrutando de la música!");
    }

    /**
     * Calcula el precio final de la suscripción aplicando un 
     * porcentaje de impuesto al monto base y redondeando a 
     * dos decimales.
     *
     * @param base     Costo base de la suscripción.
     * @param impuesto Porcentaje de impuesto expresado en formato decimal (ej. 0.15).
     * @return El monto total a pagar redondeado a dos cifras decimales.
     */
    public static double calcularTarifaInicial(double base, double impuesto) {
        double total = base + (base * impuesto);
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Acumula la duración de todas las pistas del catálogo 
     * para obtener el tiempo total de reproducción continuo.
     *
     * @param tiempos Arreglo unidimensional con la duración en minutos de cada canción.
     * @return La suma total de minutos redondeada a dos cifras decimales.
     */
    public static double calcularDuracionTotal(double[] tiempos) {
        double acumulador = 0.0;
        for (int i = 0; i < tiempos.length; i++) {
            acumulador += tiempos[i];
        }
        return Math.round(acumulador * 100.0) / 100.0;
    }

    /**
     * Evalúa el total semanal de cada fila de la matriz para determinar cuál
     * canción acumuló la mayor cantidad de reproducciones.
     *
     * @param matriz Arreglo bidimensional con las reproducciones semanales por canción.
     * @return El índice de la fila correspondiente a la canción más escuchada.
     */
    public static int obtenerCancionMasEscuchada(int[][] matriz) {
        int mayorTotal = -1;
        int indiceGanador = 0;

        for (int i = 0; i < matriz.length; i++) {
            int sumaFila = sumarFilaMatriz(matriz[i]);
            if (sumaFila > mayorTotal) {
                mayorTotal = sumaFila;
                indiceGanador = i;
            }
        }
        return indiceGanador;
    }

    /**
     * Función auxiliar que suma todos los elementos enteros contenidos en una
     * fila específica de la matriz de reproducciones.
     *
     * @param fila Arreglo unidimensional que representa los datos de una canción.
     * @return La sumatoria total de los valores de la fila.
     */
    public static int sumarFilaMatriz(int[] fila) {
        int total = 0;
        for (int valor : fila) {
            total += valor;
        }
        return total;
    }

    /**
     * Realiza una búsqueda lineal insensible a mayúsculas y minúsculas para
     * localizar una canción dentro del catálogo.
     *
     * @param titulos  Arreglo unidimensional con los nombres de las canciones.
     * @param objetivo Nombre de la canción que se desea encontrar.
     * @return El índice de la canción si se encuentra; -1 en caso contrario.
     */
    public static int buscarCancion(String[] titulos, String objetivo) {
        for (int i = 0; i < titulos.length; i++) {
            if (titulos[i].equalsIgnoreCase(objetivo)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Genera un identificador alfanumérico aleatorio de cuatro dígitos con el
     * prefijo institucional para registros o transacciones.
     *
     * @return Una cadena de texto con el formato "MUS-XXXX".
     * 
     */
    public static String generarCodigoReferencia() {
        int numeroAleatorio = (int) (Math.random() * 9000) + 1000;
        return "MUS-" + numeroAleatorio;
    }
}
    

