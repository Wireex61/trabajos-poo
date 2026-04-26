package pe.edu.upeu.model;

import pe.edu.upeu.enums.EstadoCaso;

public class Vehiculo {

    private String placa;
    private String marca;
    private String modelo;
    private String denuncia;
    private EstadoCaso estado;

    // Constructor vacío (necesario para algunas librerías)
    public Vehiculo() {
    }

    // Constructor con parámetros (el que usaremos en el Controller)
    public Vehiculo(String placa, String marca, String modelo, String denuncia, EstadoCaso estado) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.denuncia = denuncia;
        this.estado = estado;
    }

    // Getters y Setters (Estilo exacto al de tu modelo Cliente)
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getDenuncia() {
        return denuncia;
    }

    public void setDenuncia(String denuncia) {
        this.denuncia = denuncia;
    }

    public EstadoCaso getEstado() {
        return estado;
    }

    public void setEstado(EstadoCaso estado) {
        this.estado = estado;
    }
}