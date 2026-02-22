package carrera;

public class Coche {

    private final String marca;
    private final String modelo;
    private final int cv;
    private final int cc;
    private final String matricula;

    private double velocidad;     // km/h
    private double kmRecorridos;  // km

    public Coche(String marca, String modelo, int cv, int cc, String matricula) {
        if (marca == null || marca.isBlank()) throw new IllegalArgumentException("Marca inválida");
        if (modelo == null || modelo.isBlank()) throw new IllegalArgumentException("Modelo inválido");
        if (matricula == null || matricula.isBlank()) throw new IllegalArgumentException("Matrícula inválida");
        if (cv <= 0) throw new IllegalArgumentException("CV inválidos");
        if (cc <= 0) throw new IllegalArgumentException("CC inválidos");

        this.marca = marca;
        this.modelo = modelo;
        this.cv = cv;
        this.cc = cc;
        this.matricula = matricula;

        this.velocidad = 0.0;
        this.kmRecorridos = 0.0;
    }

    public void acelerar(double velocidadIndicada) {
        if (velocidadIndicada < 10) {
            velocidadIndicada = 10; // mínimo exigido
        }

        double incremento;
        if (cv < 100) {
            incremento = Math.random() * velocidadIndicada;          // 0..velocidadIndicada
        } else {
            incremento = (Math.random() * velocidadIndicada) + 10;   // 10..(10+velocidadIndicada)
        }

        velocidad += incremento;
        kmRecorridos += incremento * 0.5; // 50% del incremento (según ejemplo del enunciado)
    }

    public void mostrarDatos() {
        System.out.println("=== DATOS COCHE ===");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("CV: " + cv);
        System.out.println("CC: " + cc);
        System.out.println("Matrícula: " + matricula);
        System.out.printf("Velocidad: %.2f km/h%n", velocidad);
        System.out.printf("KM recorridos: %.2f km%n", kmRecorridos);
        System.out.println("===================");
    }

    public String getMatricula() {
        return matricula;
    }

    public double getKmRecorridos() {
        return kmRecorridos;
    }
}
