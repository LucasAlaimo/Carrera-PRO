package carrera;

public class Entrada {

    public static void main(String[] args) {
        // 1) Crea dos coches
        Coche coche1 = new Coche("Porsche", "911", 385, 2981, "9111-POR");
        Coche coche2 = new Coche("Toyota", "GT86", 200, 1998, "8686-GT8");

        // 2) Crea una carrera
        Carrera carrera = new Carrera(260.0, 5);

        // 3) Asocia los coches
        carrera.addParticipante(coche1);
        carrera.addParticipante(coche2);

        // 4) Inicia la carrera
        carrera.iniciarCarrera();
    }
}
