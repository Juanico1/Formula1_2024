package edu.co.compensar.f1.gestion.servicio;
import edu.co.compensar.f1.gestion.modelo.*;
import java.util.*;
import java.util.stream.Collectors;

public class Servicios {

    private List<Equipo> equipos;
    private List<Piloto> pilotos;
    private List<Circuito> circuitos;
    private List<Carrera> carreras;

    public Servicios(CargaDatos carga) {
        this.circuitos = carga.cargarCircuitos();
        this.carreras = carga.cargarCarreras(circuitos);
        this.equipos = carga.cargarEquipos();
        this.pilotos = carga.cargarPilotos(equipos,carreras);

    }

    //Informacion de Carreras, Equipos, Pilotos y Circuitos

    //Busca una carrera por el id o null si no existe
    public Carrera buscarCarrera(String carreraId) {
        for (Carrera carrera : carreras) {
            if (carrera.getId().equals(carreraId)) {
                return carrera;
            }
        }
        return null;
    }

    //Busca un circuito por el id o null si no existe
    public Circuito buscarCircuito(String circuitoId) {
        for (Circuito c : circuitos) {
            if (c.getId().equals(circuitoId)) {
                System.out.println(c);
                return c;
            }
        }
        return null;
    }

    //Busca un piloto por el id o null si no existe
    public Piloto buscarPiloto(String pilotoId) {
        for (Piloto p : pilotos) {
            if (p.getId().equals(pilotoId)) {
                System.out.println(p);
                return p;
            }
        }
        return null;
    }

    //Busca un equipo por el id o null si no existe
    public Equipo buscarEquipo(String equipoId) {
        for (Equipo e : equipos) {
            if (e.getId().equals(equipoId)) {
                System.out.println(e);
                return e;
            }
        }
        return null;
    }

    /**
     * Devuelve la lista de pilotos ordenada por posición de llegada para la carrera dada.
     */
    public List<Piloto> obtenerTablaPosicionesPorLlegada(String carreraId) {
        //Busca la carrera con el metodo anterior
        Carrera carrera = buscarCarrera(carreraId);
        //Valida si la carrera existe, si no retorna una lista vacia
        if (carrera == null) return Collections.emptyList();

        //Filtra los pilotos que tienen resultados en esa carrera

        //Crea una lista vacia de pilotos
        List<Piloto> lista = new ArrayList<>();
        //Itera sobre todos los pilotos
        for (Piloto p : pilotos) {
            //Por cada piloto se verifica todo el mapa de resultados para ver si contiene esa carrera
            if (p.getResultados().containsKey(carrera)) {
                //Si el piloto tiene resultados en esa carrera lo agrega en la lista vacia
                lista.add(p);
            }
        }
        // Sort ordena la lista sin crear una nueva según el argumento comparador
        // comparingInt es un metodo estatico de la clase Comparator que compara valores enteros
        // Compara el retorno de la posición de llegada de cada piloto del arreglo
        lista.sort(Comparator.comparingInt(p -> p.getResultados().get(carrera).getPosicionLlegada()));
        //Retorna la lista de pilotos ordenada
        return lista;
    }

    public List<Equipo> posicionesEscuderiasEnCarrera(String carreraId) {
        //Busca la carrera con el metodo anterior
        Carrera carrera = buscarCarrera(carreraId);
        //Valida si la carrera existe, si no retorna una lista vacia
        if (carrera == null) return Collections.emptyList();

        //Inicializar el mapa de puntos por equipo, la clave es el equipo y el valor los puntos
        Map<Equipo, Integer> puntos = new HashMap<>();
        //Inicializamos todos los equipos con 0 puntos
        for (Equipo e : equipos) puntos.put(e, 0);

        //Recorre todos los pilotos
        for (Piloto p : pilotos) {
            //Valida si el piloto tiene resultados para esa carrera
            if (p.getResultados().containsKey(carrera)) {
                //Crea un objeto tipo equipo para pasarlo al Mapa
                Equipo e = p.getEquipo();
                //Crea una variable entera que obtiene los puntos del piloto
                int pts = p.getResultados().get(carrera).getPuntos();
                //Le pasa al mapa el equipo y suma los puntos
                puntos.put(e, puntos.get(e) + pts);
            }
        }

        //Se crea una lista ordenada con todos los puntos para organizarlos
        List<Equipo> orden = new ArrayList<>(equipos);

        //Ordena la lista de equipos según los puntos de forma descendente
        orden.sort((e1, e2) -> Integer.compare(puntos.get(e2), puntos.get(e1)));

        //Imprime la posición del equipo, el nombre y los puntos
        int posicion = 1;
        for (Equipo e : orden) {
            System.out.println(posicion++ + ". " + e.getNombre() + ": " + puntos.get(e) + " pts");
        }

        return orden;
    }

    public Map<Piloto, Integer> puntosPilotosAcumuladosHastaCarrera(String carreraId) {
        //Busca la carrera con el metodo anterior
        Carrera target = buscarCarrera(carreraId);
        //Valida si la carrera existe, si no retorna un mapa vacio
        if (target == null) return Collections.emptyMap();

        // Seleccionar carreras hasta la carera objetivo
        List<Carrera> hasta = new ArrayList<>();
        //Itera sobre todas las carreras
        for (Carrera c : carreras) {
            //Si la carrera actual NO es posterior a la carrera objetivo, la incluye en la lista hasta
            if (!c.getFechaPrincipal().isAfter(target.getFechaPrincipal())) {
                hasta.add(c);
            }
        }

        // Calcular puntos acumulados por piloto
        // Crea un mapa para guardar los puntos acumulados de cada piloto
        Map<Piloto, Integer> acumulado = new HashMap<>();
        //Itera sobre todos los pilotos
        for (Piloto p : pilotos) {
            //Contador de puntos que se inicia en 0
            int total = 0;
            //Recorre la lista hasta para cada piloto
            for (Carrera c : hasta) {
                //Si el piloto tiene resultados en esa carrera, suma los puntos
                if (p.getResultados().containsKey(c)) {
                    //Obtiene los puntos del piloto hasta esa carrera
                    total += p.getResultados().get(c).getPuntos();
                }
            }
            //Después de calcular el total, lo guarda en el mapa
            acumulado.put(p, total);
        }

        // Ordenar por puntos descendentes y devolver LinkedHashMap manteniendo el orden
        // Convierte en un conjunto de pares (Piloto, puntos)
        // stream indica que se trabajara como un flujo de datos
        return acumulado.entrySet().stream()
                //Genera un comparador que ordena los elementos por el valor del mapa, es decir el entero
                //reversed invierte el orden para que sea de mayor a menor
                .sorted(Map.Entry.<Piloto, Integer>comparingByValue().reversed())
                //Construye un Nuevo Mapa
                .collect(Collectors.toMap(
                        Map.Entry::getKey, //Extrae la clave de Piloto
                        Map.Entry::getValue, //Extrae el valor de Puntos
                        (e1, e2) -> e1, //Que hacer si hay claves duplicadas, mantiene el primero e1
                        LinkedHashMap::new //Indica que el resultado va a ser un LinkedHashMap
                ));
    }

    public Map<Equipo, Integer> puntosConstructoresAcumuladosHastaCarrera(String carreraId) {
        //Busca la carrera con el metodo anterior
        Carrera target = buscarCarrera(carreraId);
        //Valida si la carrera existe, si no retorna un mapa vacio
        if (target == null) return Collections.emptyMap();

        // Seleccionar carreras hasta la carera objetivo
        List<Carrera> hasta = new ArrayList<>();
        //Itera sobre todas las carreras
        for (Carrera c : carreras) {
            //Si la carrera actual NO es posterior a la carrera objetivo, la incluye en la lista hasta
            if (!c.getFechaPrincipal().isAfter(target.getFechaPrincipal())) {
                hasta.add(c);
            }
        }

        // Calcular puntos acumulados por escuderia
        // Crea un mapa para guardar los puntos acumulados de cada escuderia
        Map<Equipo, Integer> acumulado = new HashMap<>();
        //Itera sobre todos los equipos
        //Asigna al Mapa como clave cada equipo, y como puntos inciales 0
        for (Equipo e : equipos) acumulado.put(e, 0);

        //Recorre todos los pilotos y las carreras en donde tienen resultados
        for (Piloto p : pilotos) {
            for (Carrera c : hasta) {
                //Valida si el piloto tiene resultados para esa carrera
                if (p.getResultados().containsKey(c)) {
                    //Crea un objeto tipo equipo para pasarlo al Mapa
                    Equipo e = p.getEquipo();
                    //Crea una variable entera que obtiene los puntos del piloto
                    int pts = p.getResultados().get(c).getPuntos();
                    //Le pasa al mapa el equipo y suma los puntos
                    acumulado.put(e, acumulado.get(e) + pts);
                }
            }
        }

        // Ordenar por puntos descendentes y devolver LinkedHashMap manteniendo el orden
        // Convierte en un conjunto de pares (Equipo, puntos)
        // stream indica que se trabajara como un flujo de datos
        return acumulado.entrySet().stream()
                //Genera un comparador que ordena los elementos por el valor del mapa, es decir el entero
                //reversed invierte el orden para que sea de mayor a menor
                .sorted(Map.Entry.<Equipo, Integer>comparingByValue().reversed())
                //Construye un Nuevo Mapa
                .collect(Collectors.toMap(
                        Map.Entry::getKey, //Extrae la clave de Equipo
                        Map.Entry::getValue, //Extrae el valor de Puntos
                        (e1, e2) -> e1, //Que hacer si hay claves duplicadas, mantiene el primero e1
                        LinkedHashMap::new //Indica que el resultado va a ser un LinkedHashMap
                ));
    }

    public String compararEquipos(String equipoId1, String equipoId2) {
        // Busca los equipos con el metodo anterior buscar equipo
        Equipo e1 = buscarEquipo(equipoId1);
        Equipo e2 = buscarEquipo(equipoId2);

        // Si algun equipo no existe retorna un mensaje de error
        if (e1 == null || e2 == null) {
            return "Uno o ambos equipos no existen.";
        }

        // Obtener los puntos acumulados finales
        Map<Equipo, Integer> clasificacion = puntosConstructoresAcumuladosHastaCarrera(
                carreras.get(carreras.size() - 1).getId() // Usando el metodo de puntos acumulados hasta carrera obtiene la ultima con la longitud del arreglo
                                                        // menos uno y obtiene el id para pasarlo al metodo
        );

        int puntos1 = clasificacion.getOrDefault(e1, 0); //Se guarda el valor de la clave segun la llave osea el equipo
        int puntos2 = clasificacion.getOrDefault(e2, 0); //Si algun equipo no tiene puntos le asigna 0 por default

        // Obtener posiciones (basado en el orden del LinkedHashMap)
        int pos1 = 1, pos2 = 1; // Variables que almacenaran las posiciones del equipo 1 y 2
        int index = 1; //Contador

        //Bucle que recorre todas las claves del mapa clasificacion
        for (Equipo e : clasificacion.keySet()) { //keyset devuelve un set con todas las claves de los equipos
            if (e.equals(e1)) pos1 = index; // Si el equipo actual es igual al equipo que se esta buscando se le asigna como posicion el contador
            if (e.equals(e2)) pos2 = index;
            index++;
        }

        return String.format("""
        Comparación de Equipos:
        %s -> Posición: %d, Puntos: %d
        %s -> Posición: %d, Puntos: %d
        """, e1.getNombre(), pos1, puntos1, e2.getNombre(), pos2, puntos2);
    }

    public String compararPilotos(String pilotoId1, String pilotoId2) {
        // Buscar los pilotos
        Piloto p1 = buscarPiloto(pilotoId1);
        Piloto p2 = buscarPiloto(pilotoId2);

        if (p1 == null || p2 == null) {
            return "Uno o ambos pilotos no existen.";
        }

        // Obtener los puntos acumulados finales
        Map<Piloto, Integer> clasificacion = puntosPilotosAcumuladosHastaCarrera(
                carreras.get(carreras.size() - 1).getId() // última carrera
        );

        int puntos1 = clasificacion.getOrDefault(p1, 0);
        int puntos2 = clasificacion.getOrDefault(p2, 0);

        // Obtener posiciones (basado en el orden del LinkedHashMap)
        int pos1 = 1, pos2 = 1;
        int index = 1;
        for (Piloto p : clasificacion.keySet()) {
            if (p.equals(p1)) pos1 = index;
            if (p.equals(p2)) pos2 = index;
            index++;
        }

        return String.format("""
        Comparación de Pilotos:
        %s %s -> Posición: %d, Puntos: %d
        %s %s -> Posición: %d, Puntos: %d
        """, p1.getNombre(), p1.getApellido(), pos1, puntos1,
                p2.getNombre(), p2.getApellido(), pos2, puntos2);
    }
}