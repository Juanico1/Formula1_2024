package edu.co.compensar.f1.gestion.modelo;
import java.util.Map;

//Representa un piloto de la Formula 1

public class Piloto extends EntidadBase{
    private String nombre;
    private String apellido;
    private Equipo equipo;
    private int edad;
    private String paisOrigen;
    private int campeonatosGanados;
    private int carrerasDisputadas;
    private int puntosTemporada;
    private Map<Carrera, Resultado> resultados;

    public Piloto(String id, String nombre, String apellido, Equipo equipo, int edad,
                  String paisOrigen, int campeonatosGanados, int carrerasDisputadas,
                  int puntosTemporada, Map<Carrera, Resultado> resultados) {
        super(id);
        this.nombre = nombre;
        this.apellido = apellido;
        this.equipo = equipo;
        this.edad = edad;
        this.paisOrigen = paisOrigen;
        this.campeonatosGanados = campeonatosGanados;
        this.carrerasDisputadas = carrerasDisputadas;
        this.puntosTemporada = puntosTemporada;
        this.resultados = resultados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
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

    public int getCarrerasDisputadas() {
        return carrerasDisputadas;
    }

    public void setCarrerasDisputadas(int carrerasDisputadas) {
        this.carrerasDisputadas = carrerasDisputadas;
    }

    public int getPuntosTemporada() {
        return puntosTemporada;
    }

    public void setPuntosTemporada(int puntosTemporada) {
        this.puntosTemporada = puntosTemporada;
    }

    public Map<Carrera, Resultado> getResultados() {
        return resultados;
    }

    public void setResultados(Map<Carrera, Resultado> resultados) {
        this.resultados = resultados;
    }

    public static class Resultado {
        private int posicionSalida;
        private int posicionLlegada;
        private int puntos;

        public Resultado(int posicionSalida, int posicionLlegada, int puntos) {
            this.posicionSalida = posicionSalida;
            this.posicionLlegada = posicionLlegada;
            this.puntos = puntos;
        }

        public int getPosicionSalida() {
            return posicionSalida;
        }

        public void setPosicionSalida(int posicionSalida) {
            this.posicionSalida = posicionSalida;
        }

        public int getPosicionLlegada() {
            return posicionLlegada;
        }

        public void setPosicionLlegada(int posicionLlegada) {
            this.posicionLlegada = posicionLlegada;
        }

        public int getPuntos() {
            return puntos;
        }

        public void setPuntos(int puntos) {
            this.puntos = puntos;
        }

    }

    @Override
    public String toString() {
        String info =
                "\n Nombre Completo= " + nombre + " " + apellido +
                "\n Equipo=" + equipo.getNombre() +
                "\n Edad=" + edad +
                "\n Pais Origen=" + paisOrigen +
                "\n Campeonatos Ganados=" + campeonatosGanados +
                "\n Carreras Disputadas=" + carrerasDisputadas +
                "\n Puntos Temporada=" + puntosTemporada +
                "\n Resultados=";

        if (resultados != null && !resultados.isEmpty()) {
            for (Map.Entry<Carrera, Resultado> entry : resultados.entrySet()) {
                Carrera carrera = entry.getKey();
                Resultado resultado = entry.getValue();
                info += "    - " + carrera.getCircuito().getNombre() + ": salida=" + resultado.getPosicionSalida() +
                        ", llegada=" + resultado.getPosicionLlegada() +
                        ", puntos=" + resultado.getPuntos() + "\n";
            }
        } else {
            info += "    Sin resultados registrados\n";
        }
        return info;
    }
}
