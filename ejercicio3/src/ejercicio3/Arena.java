package ejercicio3;
import java.util.ArrayList;

public class Arena {
    private String nombreA;
    private String nombreB;
    private ArrayList<Personaje> equipoA;
    private ArrayList<Personaje> equipoB;

    public Arena(String nombreA, String nombreB) {
        this.nombreA = nombreA;
        this.nombreB = nombreB;
        this.equipoA = new ArrayList<>();
        this.equipoB = new ArrayList<>();
    }

    public void agregar(Personaje p, String equipo) {
        if (nombreA.equals(equipo)) {
            equipoA.add(p);
        } else if (nombreB.equals(equipo)) {
            equipoB.add(p);
        }
    }

    public void mostrarEquipos() {
        mostrarEquipo(nombreA, equipoA);
        mostrarEquipo(nombreB, equipoB);
    }

    public String combatir(int maxRondas) {
        for (int ronda = 1; ronda <= maxRondas; ronda++) {
            System.out.println("--- Ronda " + ronda + " ---");
            if (turno(equipoA, equipoB)) {return nombreA;}
            if (turno(equipoB, equipoA)) {return nombreB;}
        }
        return "EMPATE";
    }

    private boolean turno(ArrayList<Personaje> atacantes, ArrayList<Personaje> defensores) {
        for (Personaje atacante : atacantes) {
            if (!atacante.estaVivo()) {continue;}
            Personaje objetivo = primerVivo(defensores);
            if (objetivo == null) {return true;}

            int danio = atacante.atacar(objetivo);

            System.out.printf("%s (%s) -> %s: %d de danio [%d/%d]%n",
                    atacante.getNombre(), atacante.getTipo(), objetivo.getNombre(),
                    danio, objetivo.getVida(), objetivo.getVidaMaxima());

            if (!objetivo.estaVivo()) {System.out.println("   " + objetivo.getNombre() + " ha caido");}
            if (primerVivo(defensores) == null) {return true;}
        }
        return primerVivo(defensores) == null;
    }

    private Personaje primerVivo(ArrayList<Personaje> equipo) {
        for (Personaje p : equipo) {if (p.estaVivo()) {return p;}}
        return null;
    }

    private void mostrarEquipo(String nombre, ArrayList<Personaje> equipo) {
        System.out.println(nombre + ":");
        for (Personaje p : equipo) {System.out.println("  " + p);}
    }
}
