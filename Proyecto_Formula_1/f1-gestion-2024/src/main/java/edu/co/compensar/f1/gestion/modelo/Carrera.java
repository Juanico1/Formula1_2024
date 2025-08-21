package edu.co.compensar.f1.gestion.modelo;
import java.time.LocalDate;

//Representa una carrera en la temporada, incluyendo fecha de carrera principal y sprint

public class Carrera extends EntidadBase{

    private Circuito circuito;
    private LocalDate fechaPrincipal;

    public Carrera(String id, Circuito circuito, LocalDate fechaPrincipal) {
        super(id);
        this.circuito = circuito;
        this.fechaPrincipal = fechaPrincipal;
    }

    public Circuito getCircuito() {
        return circuito;
    }

    public void setCircuito(Circuito circuito) {
        this.circuito = circuito;
    }

    public LocalDate getFechaPrincipal() {
        return fechaPrincipal;
    }

    public void setFechaPrincipal(LocalDate fechaPrincipal) {
        this.fechaPrincipal = fechaPrincipal;
    }

}
