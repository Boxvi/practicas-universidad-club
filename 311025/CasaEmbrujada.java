import java.util.Scanner;

/**
 * CasaEmbrujada
 * por Boxvi
 * 31/10/2024
 * Version 1.0 de una casa embrujada con exploración y trampas.
 * 
 * falta agregar más detalles y enemigos.
 * echo para que sea modular y fácil de expandir.
 * 
 * github.com/Boxvi
 * 
 * https://github.com/Boxvi/practicas-universidad-club/311025/CasaEmbrujada.java
 * 
 * wpp: +593996373990
 */

public class CasaEmbrujada {

    static class Jugador {
        private String nombre;
        private int salud;
        private int miedo;

        public Jugador(String nombre) {
            this.nombre = nombre;
            this.salud = 100;
            this.miedo = 0;
        }

        public void mostrarEstado() {
            System.out.println("\n=== ESTADO DE " + nombre.toUpperCase() + " ===");
            System.out.println("Salud: " + salud);
            System.out.println("Miedo: " + miedo);
        }

        public boolean estaVivo() {
            return salud > 0;
        }

        public boolean tieneMiedoMaximo() {
            return miedo >= 100;
        }
    }

    static class Trampas {
        private String nombre;
        private int daño;
        private int miedo;

        public Trampas(String nombre, int daño, int miedo) {
            this.nombre = nombre;
            this.daño = daño;
            this.miedo = miedo;
        }
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("=== BIENVENIDO A MI CASITA EMBRUJADA ===");
        System.out.print("Ingresa tu nombre: ");
        String nombreJugador = scanner.nextLine();

        Jugador jugador = new Jugador(nombreJugador);

        while (jugando && jugador.estaVivo() && !jugador.tieneMiedoMaximo()) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Entrada");
            System.out.println("2. Ver estado");
            System.out.println("3. Descansar");
            System.out.println("4. Salir del juego");
            System.out.print("Elige una opción: ");

            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    explorar(jugador, scanner);
                    break;
                case 2:
                    jugador.mostrarEstado();
                    break;
                case 3:
                    System.out.println("Has elegido descansar.");
                    break;
                case 4:
                    System.out.println("Saliendo del juego...");
                    jugando = false;
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    private static void explorar(Jugador jugador, Scanner scanner) {
        System.out.println("\nTe adentras en la casa embrujada...");
        System.out.println("\nObservas tu alrededor con cautela.");
        System.out.println("\nNotas dos puertas frente a ti:");

        System.out.println("1. Puerta de la izquierda (BIBLIOTECA) ");
        System.out.println("2. Puerta de la derecha (Pasillo oscuro) ");
        System.out.print("Elige una puerta (1 o 2): ");

        int eleccion = scanner.nextInt();

        switch (eleccion) {
            case 1:
                biblioteca(jugador, scanner);
                break;
            case 2:
                pasilloOscuro(jugador, scanner);
                break;
            default:
                System.out.println("Opción no válida. Regresas al pasillo principal.");
                break;
        }
    }

    private static void biblioteca(Jugador jugador, Scanner scanner) {

        System.out.println("\nTe adentras en la biblioteca...");
        System.out.println("\nObservas estanterías llenas de libros polvorientos.");
        System.out.println("\nNotas una puerta frente a ti:");

        System.out.println("1. Puerta (Sotano) ");
        System.out.println("2. Regresar a la entrada ");
        System.out.print("Elige una opción (1 o 2): ");

        int eleccion = scanner.nextInt();

        switch (eleccion) {
            case 1:
                sotano(jugador, scanner);
                break;
            case 2:
                return;
            default:
                System.out.println("Opción no válida. Regresas a la biblioteca.");
                biblioteca(jugador, scanner);
                break;
        }
    }

    private static void pasilloOscuro(Jugador jugador, Scanner scanner) {
        System.out.println("\nTe adentras en el pasillo oscuro...");
        System.out.println("\nEl ambiente es frío y tenebroso.");

        System.out.println("1. Puerta (Atico) ");
        System.out.println("2. Regresar a la entrada ");
        System.out.print("Elige una opción (1 o 2): ");
        int eleccion = scanner.nextInt();

        switch (eleccion) {
            case 1:
                atico(jugador, scanner);
                return;
            case 2:
                return;
            default:
                System.out.println("Opción no válida. Regresas al pasillo oscuro.");
                pasilloOscuro(jugador, scanner);
                break;
        }

    }

    private static void sotano(Jugador jugador, Scanner scanner) {
        System.out.println("\nTe adentras en el sótano...");
        System.out.println("\nEl ambiente es húmedo y oscuro.");

        System.out.println("1. Regresar a la biblioteca ");
        System.out.print("Elige una opción (1 o 2): ");

        int eleccion = scanner.nextInt();

        switch (eleccion) {
            case 1:
                System.out.println("\nRegresas a la biblioteca.");
                biblioteca(jugador, scanner);
                break;
            default:
                System.out.println("Opción no válida. Regresas al sótano.");
                sotano(jugador, scanner);
                break;
        }
    }

    private static void atico(Jugador jugador, Scanner scanner) {
        System.out.println("\nTe adentras en el ático...");
        System.out.println("\nEl ambiente es polvoriento y lleno de telarañas.");

        System.out.println("1. Explorar el ático ");
        System.out.println("2. Regresar al pasillo oscuro ");

        System.out.print("Elige una opción (1 o 2): ");

        int eleccion = scanner.nextInt();

        switch (eleccion) {
            case 1:
                System.out.println("\nExploras el ático...");
                // Aquí puedes agregar más detalles sobre la exploración del ático
                explorarAtico(jugador, scanner);
                break;
            case 2:
                System.out.println("\nRegresas al pasillo oscuro.");
                pasilloOscuro(jugador, scanner);
                break;
            default:
                System.out.println("Opción no válida. Regresas al ático.");
                atico(jugador, scanner);
                break;
        }

    }

    private static void explorarAtico(Jugador jugador, Scanner scanner) {
        System.out.println("\nEncuentras varios baúles en el ático.");

        System.out.println("1. Abrir el baúl (izquiero 1) ");
        System.out.println("2. Abrir el baúl (izquiero 2) ");
        System.out.println("3. Abrir el baúl (central 1) ");
        System.out.println("4. Abrir el baúl (central 2) ");
        System.out.println("5. Abrir el baúl (derecho 1) ");
        System.out.println("6. Abrir el baúl (derecho 2) ");
        System.out.println("7. Estado ");
        System.out.println("8. Regresar al pasillo oscuro ");

        System.out.print("Elige una opción (1 o 2): ");

        int eleccion = scanner.nextInt();

        switch (eleccion) {
            case 1:
                abrirBaules(jugador, scanner);
                break;
            case 2:
                abrirBaules(jugador, scanner);
                break;
            case 3:
                abrirBaules(jugador, scanner);

                break;
            case 4:
                abrirBaules(jugador, scanner);

                break;
            case 5:
                abrirBaules(jugador, scanner);

                break;
            case 6:
                abrirBaules(jugador, scanner);

                break;
            case 7:
                jugador.mostrarEstado();
                explorarAtico(jugador, scanner);
                break;
            case 8:
                System.out.println("\nRegresas al pasillo oscuro.");
                pasilloOscuro(jugador, scanner);
                break;

            default:
                System.out.println("Opción no válida. Regresas al baúl.");
                explorarAtico(jugador, scanner);
                break;
        }
    }

    private static Trampas generarEnemigoPequeno() {
        int tipo = (int) (Math.random() * 7);
        switch (tipo) {
            case 0:
                return new Trampas("Rata", 5, 5);
            case 1:
                return new Trampas("Murciélago", 5, 5);
            case 2:
                return new Trampas("Araña", 25, 10);
            case 3:
                return new Trampas("Alacran", 25, 10);
            case 4:
                return new Trampas("Serpiente", 25, 10);
            case 5:
                return new Trampas("Cucaracha", 5, 5);
            default:
                return new Trampas("Tesoro", 0, 0);
        }
    }

    private static void miedoAnd(Jugador jugador, Trampas trampas, Scanner scanner) {
        System.out.println("\n=== Abres Baúl ===");
        System.out.println("Has encontrado un " + trampas.nombre + "!");
        System.out.println("Miedo: " + trampas.miedo + ", Daño: " + trampas.daño);
        jugador.miedo += trampas.miedo;
        jugador.salud -= trampas.daño;
        if (trampas.nombre.equals("Tesoro")) {
            System.out.println("¡Has encontrado un tesoro! No hay daño ni miedo.");
            return;
        }
        explorarAtico(jugador, scanner);

    }

    private static void abrirBaules(Jugador jugador, Scanner scanner) {
        if (Math.random() < 0.70) {
            Trampas trampa = generarEnemigoPequeno();

            miedoAnd(jugador, trampa, scanner);

        } else {
            System.out.println("\nEl baúl está vacío.");
            explorarAtico(jugador, scanner);
        }
    }

}
