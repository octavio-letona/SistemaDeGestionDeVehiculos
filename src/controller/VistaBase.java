package controller;

/** Contrato de configuración que toda vista controlada debe completar. */
public abstract class VistaBase {
    protected abstract void configurarTabla();

    protected abstract void configurarEventos();
}
