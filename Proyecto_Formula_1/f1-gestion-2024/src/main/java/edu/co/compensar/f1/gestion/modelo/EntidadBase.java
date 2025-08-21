package edu.co.compensar.f1.gestion.modelo;

//Clase Base para generar y reutlizar identificadores para todas las clases

public abstract class EntidadBase {
    private final String id;

    public EntidadBase(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
