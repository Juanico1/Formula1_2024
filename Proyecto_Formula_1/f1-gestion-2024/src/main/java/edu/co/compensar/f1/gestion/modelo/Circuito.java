package edu.co.compensar.f1.gestion.modelo;

//Representa un circuito de la Formula 1

public class Circuito extends EntidadBase{
    private String nombre;
    private String pais;
    private double longitudKm;
    private int numeroVueltas;

    public Circuito(String id, String nombre, String pais, double longitudKm, int numeroVueltas) {
        super(id);
        this.nombre = nombre;
        this.pais = pais;
        this.longitudKm = longitudKm;
        this.numeroVueltas = numeroVueltas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public double getLongitudKm() {
        return longitudKm;
    }

    public void setLongitudKm(double longitudKm) {
        this.longitudKm = longitudKm;
    }

    public int getNumeroVueltas() {
        return numeroVueltas;
    }

    public void setNumeroVueltas(int numeroVueltas) {
        this.numeroVueltas = numeroVueltas;
    }

    @Override
    public String toString() {
        return
                "\n Nombre= " + nombre +
                "\n Pais= " + pais +
                "\n LongitudKm=" + longitudKm +
                "\n Numero de Vueltas=" + numeroVueltas;
    }
}
