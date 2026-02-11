import java.util.*;

// Clase base para los jugadores
abstract class Jugador {
    String nombre;
    boolean estaVivo = true;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public abstract void realizarAccion();
}

// Clase para el Tripulante
class Tripulante extends Jugador {
    int tareasCompletadas = 0;

    public Tripulante(String nombre) {
        super(nombre);
    }

    @Override
    public void realizarAccion() {
        if (estaVivo) {
            tareasCompletadas++;
            System.out.println(nombre + " ha completado una tarea. (Total: " + tareasCompletadas + ")");
        }
    }
}

// Clase para el Impostor
class Impostor extends Jugador {
    public Impostor(String nombre) {
        super(nombre);
    }

    @Override
    public void realizarAccion() {
        System.out.println(nombre + " está saboteando y buscando a quién eliminar...");
    }

    public void eliminar(Jugador victima) {
        if (victima instanceof Tripulante && victima.estaVivo) {
            victima.estaVivo = false;
            System.out.println("¡" + nombre + " ha eliminado a " + victima.nombre + "!");
        }
    }
}

public class SimuladorAmongUs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Jugador> jugadores = new ArrayList<>();

        // 1. Configuración inicial
        jugadores.add(new Tripulante("Azul"));
        jugadores.add(new Tripulante("Rojo"));
        jugadores.add(new Impostor("Negro")); // El impostor oculto

        System.out.println("--- BIENVENIDO A AMONG US (JAVA SIM) ---");

        // 2. Simulación de una ronda
        for (Jugador j : jugadores) {
            j.realizarAccion();
        }

        // Simular un asesinato
        ((Impostor) jugadores.get(2)).eliminar(jugadores.get(0));

        // 3. Sistema de Votación
        System.out.println("\n--- REUNIÓN DE EMERGENCIA ---");
        System.out.println("Alguien ha reportado un cuerpo. ¿Por quién votas?");
        for (int i = 0; i < jugadores.size(); i++) {
            if (jugadores.get(i).estaVivo) {
                System.out.println(i + ". " + jugadores.get(i).nombre);
            }
        }

        int voto = sc.nextInt();
        System.out.println("Has votado a: " + jugadores.get(voto).nombre);

        if (jugadores.get(voto) instanceof Impostor) {
            System.out.println("¡Victoria! " + jugadores.get(voto).nombre + " era el Impostor.");
        } else {
            System.out.println(jugadores.get(voto).nombre + " no era el Impostor. (Derrota)");
        }

        sc.close();
    }
}
