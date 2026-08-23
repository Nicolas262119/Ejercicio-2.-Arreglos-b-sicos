import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("TORNEO UNIVERSITARIO DE VIDEOJUEGOS");
        System.out.println("----------------------------------");

        Jugador jugador = crearJugador(teclado);

        int opcion = 0;

        while (opcion != 9) {
            System.out.println("\nMENÚ PRINCIPAL");
            System.out.println(
                "Jugador activo: " + jugador.getNickname()
            );
            System.out.println("1. Nuevo jugador");
            System.out.println("2. Registrar nueva partida");
            System.out.println("3. Consultar puntajes");
            System.out.println("4. Consultar una partida");
            System.out.println("5. Modificar puntaje");
            System.out.println("6. Mostrar promedio");
            System.out.println("7. Mostrar mejor y peor puntaje");
            System.out.println("8. Consultar partidas disponibles");
            System.out.println("9. Salir");

            opcion = leerEntero(
                teclado,
                "Seleccione una opción: "
            );

            if (opcion == 1) {
                jugador = crearJugador(teclado);

                System.out.println(
                    "Nuevo jugador creado correctamente."
                );

            } else if (opcion == 2) {
                registrarPartida(teclado, jugador);

            } else if (opcion == 3) {
                jugador.mostrarPuntajes();

            } else if (opcion == 4) {
                consultarPartida(teclado, jugador);

            } else if (opcion == 5) {
                modificarPuntaje(teclado, jugador);

            } else if (opcion == 6) {
                mostrarPromedio(jugador);

            } else if (opcion == 7) {
                mostrarMayorYMenor(jugador);

            } else if (opcion == 8) {
                System.out.println(
                    "Partidas registradas: "
                    + jugador.getCantidadPartidas()
                );

                System.out.println(
                    "Partidas disponibles: "
                    + jugador.getPartidasDisponibles()
                );

            } else if (opcion == 9) {
                System.out.println("Programa finalizado.");

            } else {
                System.out.println(
                    "Opción inválida. Ingrese un número del 1 al 9."
                );
            }
        }

        teclado.close();
    }

    private static Jugador crearJugador(Scanner teclado) {
        System.out.println("\nDATOS DEL JUGADOR");

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Nickname: ");
        String nickname = teclado.nextLine();

        int edad = leerEntero(teclado, "Edad: ");

        while (edad <= 0) {
            System.out.println(
                "La edad debe ser mayor que cero."
            );

            edad = leerEntero(teclado, "Edad: ");
        }

        Jugador nuevoJugador = new Jugador(
            nombre,
            nickname,
            edad
        );

        return nuevoJugador;
    }

    private static void registrarPartida(
        Scanner teclado,
        Jugador jugador
    ) {
        if (jugador.getPartidasDisponibles() == 0) {
            System.out.println(
                "No hay espacio para registrar más partidas."
            );
        } else {
            int puntaje = leerEntero(
                teclado,
                "Ingrese el puntaje entre 0 y 100: "
            );

            boolean registrado =
                jugador.registrarPuntaje(puntaje);

            if (registrado) {
                System.out.println(
                    "Puntaje registrado correctamente."
                );
            } else {
                System.out.println(
                    "Puntaje inválido. Debe estar entre 0 y 100."
                );
            }
        }
    }

    private static void consultarPartida(
        Scanner teclado,
        Jugador jugador
    ) {
        int numeroPartida = leerEntero(
            teclado,
            "Ingrese el número de partida: "
        );

        int puntaje =
            jugador.consultarPuntaje(numeroPartida);

        if (puntaje == -1) {
            System.out.println(
                "La partida indicada no ha sido registrada."
            );
        } else {
            System.out.println(
                "Puntaje de la partida "
                + numeroPartida
                + ": "
                + puntaje
            );
        }
    }

    private static void modificarPuntaje(
        Scanner teclado,
        Jugador jugador
    ) {
        int numeroPartida = leerEntero(
            teclado,
            "Ingrese el número de partida: "
        );

        int nuevoPuntaje = leerEntero(
            teclado,
            "Ingrese el nuevo puntaje: "
        );

        boolean modificado =
            jugador.modificarPuntaje(
                numeroPartida,
                nuevoPuntaje
            );

        if (modificado) {
            System.out.println(
                "Puntaje modificado correctamente."
            );
        } else {
            System.out.println(
                "No se pudo modificar el puntaje."
            );

            System.out.println(
                "Revise el número de partida "
                + "y que el puntaje esté entre 0 y 100."
            );
        }
    }

    private static void mostrarPromedio(
        Jugador jugador
    ) {
        double promedio = jugador.calcularPromedio();

        if (promedio == -1) {
            System.out.println(
                "No hay partidas registradas."
            );
        } else {
            System.out.println(
                "Promedio de puntajes: " + promedio
            );
        }
    }

    private static void mostrarMayorYMenor(
        Jugador jugador
    ) {
        int mayor = jugador.obtenerMayor();
        int menor = jugador.obtenerMenor();

        if (mayor == -1) {
            System.out.println(
                "No hay partidas registradas."
            );
        } else {
            System.out.println(
                "Mejor puntaje: " + mayor
            );

            System.out.println(
                "Peor puntaje: " + menor
            );
        }
    }

    private static int leerEntero(
        Scanner teclado,
        String mensaje
    ) {
        System.out.print(mensaje);

        while (!teclado.hasNextInt()) {
            System.out.println(
                "Entrada inválida. Debe ingresar un número entero."
            );

            teclado.nextLine();
            System.out.print(mensaje);
        }

        int numero = teclado.nextInt();
        teclado.nextLine();

        return numero;
    }
}