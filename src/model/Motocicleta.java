package model;

public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String codigo, String marca, double tarifaDiaria, int cilindrada) {
        super(codigo, marca, tarifaDiaria);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public String mostrarTipo() {
        return "Motocicleta";
    }

    @Override
    public String getInfo() {
        return getMarca() + " - " + cilindrada + " cc";
    }
}
