package carrera;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Carrera {

    private enum TipoVuelta { NORMAL, EXTRA }

    private final List<Coche> participantes = new ArrayList<>(2);
    private Coche ganador; // null al inicio

    private final double kmTotales;
    private final int numeroVueltas;

    public Carrera(double kmTotales, int numeroVueltas) {
        if (kmTotales <= 0) throw new IllegalArgumentException("kmTotales debe ser > 0");
        if (numeroVueltas <= 0) throw new IllegalArgumentException("numeroVueltas debe ser > 0");

        this.kmTotales = kmTotales;
        this.numeroVueltas = numeroVueltas;
    }

    public void addParticipante(Coche coche) {
        if (coche == null) throw new IllegalArgumentException("Coche nulo");
        if (participantes.size() >= 2) throw new IllegalStateException("La carrera solo admite 2 participantes");
        participantes.add(coche);
    }

    public void iniciarCarrera() {
        if (participantes.size() != 2) {
            System.out.println("No se puede iniciar la carrera: deben existir exactamente 2 participantes.");
            return;
        }

        System.out.println("\n🏁 INICIO DE CARRERA");
        System.out.println("Circuito: " + kmTotales + " km | Vueltas iniciales: " + numeroVueltas);

        System.out.println("\nParticipantes:");
        participantes.forEach(c -> {  // lambda (funcional)
            c.mostrarDatos();
            System.out.println();
        });

        // Vueltas iniciales
        for (int vuelta = 1; vuelta <= numeroVueltas; vuelta++) {
            ejecutarVuelta(vuelta, TipoVuelta.NORMAL);
        }

        // Vueltas extra si nadie llega a kmTotales
        int vueltaExtra = numeroVueltas + 1;
        while (participantes.stream().noneMatch(c -> c.getKmRecorridos() >= kmTotales)) { // stream (funcional)
            ejecutarVuelta(vueltaExtra, TipoVuelta.EXTRA);
            vueltaExtra++;
        }

        // Ganador: el que más km haya recorrido
        ganador = participantes.stream()
                .max(Comparator.comparingDouble(Coche::getKmRecorridos)) // method reference (funcional)
                .orElse(null);

        System.out.println("\n✅ FIN DE CARRERA");
        System.out.println("El ganador ha sido el coche con matrícula " + ganador.getMatricula());

        System.out.println("\nEstado final:");
        participantes.forEach(c -> {
            c.mostrarDatos();
            System.out.println();
        });
    }

    private void ejecutarVuelta(int numero, TipoVuelta tipo) {
        System.out.println("\n--- VUELTA " + numero + " (" + tipo + ") ---");

        // velocidad indicada aleatoria 10..50
        participantes.forEach(c -> c.acelerar(10 + Math.random() * 40)); // lambda

        // mostrar progreso (funcional)
        participantes.forEach(c ->
                System.out.printf("(%s) km: %.2f%n", c.getMatricula(), c.getKmRecorridos())
        );
    }
}
