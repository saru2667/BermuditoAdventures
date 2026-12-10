package aventura.app;

import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class Juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "Escuchas a lo lejos el sonido de un sable de acero arrastrándose y rebotando lentamente por un suelo irregular, levemente solapado por lo que parecen ser pasos de una criatura que dudas de que sea humana. Cuando consigues abrir los ojos, sin siquiera recordar quién eres, te das cuenta de que estás en lo que parece ser una cárcel en una mazmorra derruida, oxidada, y con cierto olor a azufre. Logras observar algo de luz de unas velas a lo lejos que alumbran lo justo y necesario.";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "Estás en la celda. Hay una puerta en los barrotes a la derecha.",  // Posición 0
            "Sales al pasillo de las celdas y a tu derecha tienes la oficina del guardia y a tu izquierda tu celda", // Posición 1
            "Estás en la oficina del guardia y a tu izquierda tienes la puerta para volver al pasillo", // Posición 2
            // Borra las habitaciones y escribe las tuyas
    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"llave verde", null},          // Objetos en Habitación 0
            {"llave roja", "Diario del guardia"},           // Objetos en Habitación 1
            {"llave azul", "Bote de líquido extraño"},     // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];


    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

    // --- FIN DE LA DEFINICIÓN DE DATOS ---


    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'Lost in Dungeon'!");
        System.out.println("------------------------------------------");

        // TODO 1a: Muestra la descripción general del juego
        System.out.println("Escuchas a lo lejos el sonido de un sable de acero arrastrándose ");
        System.out.println("lentamente por un suelo irregular, a su vez disciernes  lo que ");
        System.out.println("parecen ser pasos de una criatura que dudas de que sea humana. Cuando ");
        System.out.println("consigues abrir los ojos, sin siquiera recordar quién eres, te das ");
        System.out.println("cuenta de que estás en lo que parece ser una cárcel en una mazmorra derruida, ");
        System.out.println("oxidada, y con cierto olor a azufre.  Logras observar algo de luz de unas ");
        System.out.println("velas a lo lejos que alumbran lo justo y necesario.");
        System.out.println("");
        // TODO 1b: Muestra la descripción de la primera habitación
        // Pista: System.out.println(habitaciones[...]);

        System.out.println("Estás en la celda. Hay una puerta en los barrotes a la derecha");
        System.out.println("Muévete por el mapa con IZQUIERDA y DERECHA");

        // TODO 2: Iniciar el bucle principal del juego (game loop)
        
        /*bucle while 
         En esta parte del codigo esta realizado el codigo while que hace que el juego se mantenga hasta
         que se escriba el comando "salir"
        */
        while (jugando) {
            System.out.print("\n> ");
            String comando = scanner.nextLine().trim().toLowerCase();
            
            /*swicht
            Aqui esta el codigo switch con sus respectivos case que son los comandos que se tienen que escribir
            para que puedas interactuar con el juego
            En los case llamamos a su metodo que esta hecho mas abajo
            */
            switch (comando) {

                case "ayuda":

                    ayuda();
                    break;

                case "derecha":
                    irDerecha();
                    break;

                case "izquierda":
                    irIzquierda();
                    break;

                case "mirar":
                    mirar();
                    break;

                case "coger":
                    System.out.println("Que objetos quieres coger");
                    String objeto = scanner.nextLine();
                    coger(objeto);
                    break;

                case "inventario":

                    mostrarInventario();
                    break;


                case "salir":
                    jugando = false;
                    break;

                default:
                    System.out.println("este comando no existe");

                    // TODO 3: Leer el comando del usuario por teclado
                    //System.out.print("\n> ");
                    //String comando = scanner.nextLine().trim().toLowerCase();

            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */


            }

        }

        System.out.println("¡Gracias por jugar!");
        scanner.close();

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */
    }

    /*
    metodo derecha
    En este metodo esta escrito el codigo que hace que nuestro personaje vaya hacia la derecha
    Esta escrito con un if y comprueba en que habitacion esta el personaje y si tiene la llave verde 
    */
    public static void irDerecha() {
        if (habitacionActual == 0 && tieneLlaveVerde) {
            if (habitacionActual < habitaciones.length - 1) {
                habitacionActual++;
                System.out.println(habitaciones[habitacionActual]);
            }
        } else if (habitacionActual != 0 && !tieneLlaveVerde) {
            if (habitacionActual < habitaciones.length - 1) {
                habitacionActual++;
                System.out.println(habitaciones[habitacionActual]);
            }
        } else {
            System.out.println("No puedes ir por ahí.");
        }
    }

    /*
    metodo izquierda
    en este metodo se comprueba donde esta  el personaje y se le resta 1 a la posicion
    */
    public static void irIzquierda() {
        if (habitacionActual > 0) {
            habitacionActual--;
            System.out.println(habitaciones[habitacionActual]);
        } else {
            System.out.println("No puedes ir por ahí.");
        }
    }
    
    /*
    metodo mirar
    con este metodo cuando escribes "mirar" te muestra lo que hay guardado en la posicion
    en la que estas por ejemplo en la primera sala la llave verde
    */
    
    public static void mirar() {
        boolean hayObjeto = false;
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            String objetoActual = objetosMapa[habitacionActual][i];
            if (objetoActual != null) {
                System.out.println("En la sala hay: " + objetoActual);
                hayObjeto = true;
            }
        }
        if (!hayObjeto) {
            System.out.println("No hay nada en la sala.");
        }
    }

    private static boolean tieneLlaveVerde = false;
    
//metodo coger
    public static void coger(String objeto) {
        boolean objetoEncontrado = false;
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            String objetoActual = objetosMapa[habitacionActual][i];

            if (objetoActual != null && objetoActual.equals(objeto)) {
                objetoEncontrado = true;

                for (int j = 0; j < inventario.length; j++) {
                    if (inventario[j] == null) {
                        inventario[j] = objeto;
                        objetosMapa[habitacionActual][i] = null;
                        System.out.println("Has cogido la " + objeto);
                    }

                    if (objeto.equals("llave verde")) {
                        tieneLlaveVerde = true;
                    }

                    return;

                }
            }
        }
    }
    
/*
    metodo ayuda
    en este metodo cuando escribes "ayuda" te imprime en pantalla la lista de comandos
*/
    public static void ayuda() {
        System.out.println("Lista de comandos:");
        System.out.println("1.derecha");
        System.out.println("2.izquierda");
        System.out.println("3.coger");
        System.out.println("4.mirar");
        System.out.println("5.inventario");
        System.out.println("6.salir");

    }
    
/*
    metodo inventario
    en este metodo te muestro lo que has ido guardando en el inventario
*/

    public static void mostrarInventario(){
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] != null) {
                System.out.println(inventario[i]);
            }
        }
    }
}
