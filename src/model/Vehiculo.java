package model;

/** Superclase abstracta: representa la información común de todo vehículo. */
public abstract class Vehiculo {
    private String marca;
    private double tarifaDiaria;
    protected String codigo;
    String categoriaInterna; // acceso default: solo para el paquete model

    public Vehiculo(String codigo, String marca, double tarifaDiaria) {
        this.codigo = codigo;
        this.marca = marca;
        this.tarifaDiaria = tarifaDiaria;
        this.categoriaInterna = "Transporte";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(double tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    /** Getter que necesita PropertyValueFactory para la columna "tipo". */
    public String getTipo() {
        return mostrarTipo();
    }

    public abstract String mostrarTipo();

    public abstract String getInfo();
}
