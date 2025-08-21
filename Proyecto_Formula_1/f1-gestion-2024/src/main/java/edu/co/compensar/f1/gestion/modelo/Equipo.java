package edu.co.compensar.f1.gestion.modelo;
import java.util.List;

//Representa un equipo de la Formula 1

public class Equipo extends EntidadBase {
    private String nombre;
    private String directorGeneral;
    private String paisOrigen;
    private int campeonatosGanados;
    private int puntosConstructores;
    private List<Piloto> pilotos;

    public Equipo(String id, String nombre, String directorGeneral, String paisOrigen,
                  int campeonatosGanados, int puntosConstructores, List<Piloto> pilotos) {
        super(id);
        this.nombre = nombre;
        this.directorGeneral = directorGeneral;
        this.paisOrigen = paisOrigen;
        this.campeonatosGanados = campeonatosGanados;
        this.puntosConstructores = puntosConstructores;
        this.pilotos = pilotos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDirectorGeneral() {
        return directorGeneral;
    }

    public void setDirectorGeneral(String directorGeneral) {
        this.directorGeneral = directorGeneral;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public int getCampeonatosGanados() {
        return campeonatosGanados;
    }

    public void setCampeonatosGanados(int campeonatosGanados) {
        this.campeonatosGanados = campeonatosGanados;
    }

    public int getPuntosConstructores() {
        return puntosConstructores;
    }

    public void setPuntosConstructores(int puntosConstructores) {
        this.puntosConstructores = puntosConstructores;
    }

    public List<Piloto> getPilotos() {
        return pilotos;
    }

    public void setPilotos(List<Piloto> pilotos) {
        this.pilotos = pilotos;
    }

    @Override
    public String toString() {
        String pilotosTexto = "";
        for (int i = 0; i < pilotos.size(); i++) {
            Piloto p = pilotos.get(i);
            pilotosTexto += p.getNombre() + " " + p.getApellido();
            if (i < pilotos.size() - 1) {
                pilotosTexto += ", ";
            }
        }
        return
                "\n Nombre= " + nombre +
                "\n Director= " + directorGeneral +
                "\n Pais= " + paisOrigen +
                "\n Campeonatos Ganados= " + campeonatosGanados +
                "\n Puntos Constructores= " + puntosConstructores +
                "\n Pilotos= " + pilotosTexto;
    }
}
