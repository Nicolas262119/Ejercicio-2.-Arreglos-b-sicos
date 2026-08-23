public class Jugador {

    private String nombre;
    private String nickname;
    private int edad;
    private int[] puntajes;
    private int cantidadPartidas;

    public Jugador(
        String nombre,
        String nickname,
        int edad
    ) {
        this.nombre = nombre;
        this.nickname = nickname;
        this.edad = edad;

        puntajes = new int[10];
        cantidadPartidas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNickname() {
        return nickname;
    }

    public int getEdad() {
        return edad;
    }

    public boolean registrarPuntaje(int puntaje) {
        if (
            puntaje < 0
            || puntaje > 100
            || cantidadPartidas >= puntajes.length
        ) {
            return false;
        }

        puntajes[cantidadPartidas] = puntaje;
        cantidadPartidas++;

        return true;
    }

    public void mostrarPuntajes() {
        if (cantidadPartidas == 0) {
            System.out.println(
                "No hay partidas registradas."
            );
            return;
        }

        System.out.println("\nPUNTAJES REGISTRADOS");

        for (int i = 0; i < cantidadPartidas; i++) {
            System.out.println(
                "Partida "
                + (i + 1)
                + ": "
                + puntajes[i]
            );
        }
    }

    public int consultarPuntaje(int numeroPartida) {
        if (
            numeroPartida < 1
            || numeroPartida > cantidadPartidas
        ) {
            return -1;
        }

        int indice = numeroPartida - 1;

        return puntajes[indice];
    }

    public boolean modificarPuntaje(
        int numeroPartida,
        int nuevoPuntaje
    ) {
        if (
            numeroPartida < 1
            || numeroPartida > cantidadPartidas
        ) {
            return false;
        }

        if (
            nuevoPuntaje < 0
            || nuevoPuntaje > 100
        ) {
            return false;
        }

        int indice = numeroPartida - 1;
        puntajes[indice] = nuevoPuntaje;

        return true;
    }

    public double calcularPromedio() {
        if (cantidadPartidas == 0) {
            return -1;
        }

        int suma = 0;

        for (int i = 0; i < cantidadPartidas; i++) {
            suma = suma + puntajes[i];
        }

        return (double) suma / cantidadPartidas;
    }

    public int obtenerMayor() {
        if (cantidadPartidas == 0) {
            return -1;
        }

        int mayor = puntajes[0];

        for (int i = 1; i < cantidadPartidas; i++) {
            if (puntajes[i] > mayor) {
                mayor = puntajes[i];
            }
        }

        return mayor;
    }

    public int obtenerMenor() {
        if (cantidadPartidas == 0) {
            return -1;
        }

        int menor = puntajes[0];

        for (int i = 1; i < cantidadPartidas; i++) {
            if (puntajes[i] < menor) {
                menor = puntajes[i];
            }
        }

        return menor;
    }

    public int getCantidadPartidas() {
        return cantidadPartidas;
    }

    public int getPartidasDisponibles() {
        return puntajes.length - cantidadPartidas;
    }
}