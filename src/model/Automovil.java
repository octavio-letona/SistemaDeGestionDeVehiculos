package model;

public class Automovil extends Vehiculo {
    private int puertas;

    public Automovil(String codigo, String marca, double tarifaDiaria, int puertas) {
        super(codigo, marca, tarifaDiaria);
        this.puertas = puertas;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    @Override
    public String mostrarTipo() {
        return "Automóvil";
    }

    @Override
    public String getInfo() {
        return getMarca() + " - " + puertas + " puertas";
    }
}
