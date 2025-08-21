package edu.co.compensar.f1.gestion.servicio;

import edu.co.compensar.f1.gestion.modelo.*;
import java.time.LocalDate;
import java.util.*;

//Carga en memoria los datos oficiales de la temporada 2024.

public class CargaDatos {

    public List<Circuito> cargarCircuitos() {
        List<Circuito> circuitos = new ArrayList<>();
        circuitos.add(new Circuito("1", "Circuito Internacional de Baréin", "Baréin", 5.412, 57));
        circuitos.add(new Circuito("2", "Circuito de la Calle de Yeda", "Arabia Saudita", 6.174, 50));
        circuitos.add(new Circuito("3", "Albert Park", "Australia", 5.278, 58));
        circuitos.add(new Circuito("4", "Suzuka", "Japón", 5.807, 53));
        circuitos.add(new Circuito("5", "Circuito Internacional de Shanghái", "China", 5.451, 56));
        circuitos.add(new Circuito("6", "Miami International Autodrome", "Estados Unidos", 5.412, 57));
        circuitos.add(new Circuito("7", "Imola (Autodromo Enzo e Dino Ferrari)", "Italia", 4.909, 63));
        circuitos.add(new Circuito("8", "Circuito de Mónaco", "Mónaco", 3.337, 78));
        circuitos.add(new Circuito("9", "Circuito Gilles Villeneuve", "Canadá", 4.361, 70));
        circuitos.add(new Circuito("10", "Circuito de Barcelona-Catalunya", "España", 4.657, 66));
        circuitos.add(new Circuito("11", "Red Bull Ring", "Austria", 4.318, 71));
        circuitos.add(new Circuito("12", "Silverstone", "Reino Unido", 5.891, 52));
        circuitos.add(new Circuito("13", "Hungaroring", "Hungría", 4.381, 70));
        circuitos.add(new Circuito("14", "Spa-Francorchamps", "Bélgica", 7.004, 44));
        circuitos.add(new Circuito("15", "Circuito de Zandvoort", "Países Bajos", 4.259, 72));
        circuitos.add(new Circuito("16", "Monza", "Italia", 5.793, 53));
        circuitos.add(new Circuito("17", "Bakú (Circuito Urbano)", "Azerbaiyán", 6.003, 51));
        circuitos.add(new Circuito("18", "Marina Bay", "Singapur", 4.940, 62));
        circuitos.add(new Circuito("19", "Circuito de las Américas", "Estados Unidos", 5.513, 56));
        circuitos.add(new Circuito("20", "Autódromo Hermanos Rodríguez", "México", 4.304, 71));
        circuitos.add(new Circuito("21", "Interlagos", "Brasil", 4.309, 69));
        circuitos.add(new Circuito("22", "Las Vegas Street Circuit", "Estados Unidos", 6.201, 50));
        circuitos.add(new Circuito("23", "Circuito Internacional de Losail", "Catar", 5.419, 57));
        circuitos.add(new Circuito("24", "Yas Marina", "Emiratos Árabes Unidos", 5.281, 58));

        return circuitos;
    }

    public List<Carrera> cargarCarreras(List<Circuito> circuitos) {
        Map<String, Circuito> mapCir = new HashMap<>(); //Crea un mapa que relaciona el id en el String y el circuito
        for (Circuito c : circuitos) mapCir.put(c.getId(), c); /*Recorre el arreglo de circuito, por cada uno que recorre
        con el put ingresa al Mapa los datos del id que es un metodo de la Entidad Base, y c que es el circuito*/
        List<Carrera> carreras = new ArrayList<>();
        carreras.add(new Carrera("1", mapCir.get("1"), LocalDate.of(2024,3,2)));
        carreras.add(new Carrera("2", mapCir.get("2"), LocalDate.of(2024, 3, 9)));
        carreras.add(new Carrera("3", mapCir.get("3"), LocalDate.of(2024, 3, 24)));
        carreras.add(new Carrera("4", mapCir.get("4"), LocalDate.of(2024, 4, 7)));
        carreras.add(new Carrera("5", mapCir.get("4"), LocalDate.of(2024, 4, 20)));
        carreras.add(new Carrera("6", mapCir.get("5"), LocalDate.of(2024, 4, 21)));
        carreras.add(new Carrera("7", mapCir.get("6"), LocalDate.of(2024, 5, 4)));
        carreras.add(new Carrera("8", mapCir.get("6"), LocalDate.of(2024, 5, 5)));
        carreras.add(new Carrera("9", mapCir.get("7"), LocalDate.of(2024, 5, 19)));
        carreras.add(new Carrera("10", mapCir.get("8"), LocalDate.of(2024, 5, 26)));
        carreras.add(new Carrera("11", mapCir.get("9"), LocalDate.of(2024, 6, 9)));
        carreras.add(new Carrera("12", mapCir.get("10"), LocalDate.of(2024, 6, 23)));
        carreras.add(new Carrera("13", mapCir.get("11"), LocalDate.of(2024, 6, 29)));
        carreras.add(new Carrera("14", mapCir.get("11"), LocalDate.of(2024, 6, 30)));
        carreras.add(new Carrera("15", mapCir.get("12"), LocalDate.of(2024, 7, 7)));
        carreras.add(new Carrera("16", mapCir.get("13"), LocalDate.of(2024, 7, 21)));
        carreras.add(new Carrera("17", mapCir.get("14"), LocalDate.of(2024, 7, 28)));
        carreras.add(new Carrera("18", mapCir.get("15"), LocalDate.of(2024, 8, 25)));
        carreras.add(new Carrera("19", mapCir.get("16"), LocalDate.of(2024, 9, 1)));
        carreras.add(new Carrera("20", mapCir.get("17"), LocalDate.of(2024, 9, 15)));
        carreras.add(new Carrera("21", mapCir.get("18"), LocalDate.of(2024, 9, 22)));
        carreras.add(new Carrera("22", mapCir.get("19"), LocalDate.of(2024, 10, 19)));
        carreras.add(new Carrera("23", mapCir.get("19"), LocalDate.of(2024, 10, 20)));
        carreras.add(new Carrera("24", mapCir.get("20"), LocalDate.of(2024, 10, 27)));
        carreras.add(new Carrera("25", mapCir.get("21"), LocalDate.of(2024, 11, 2)));
        carreras.add(new Carrera("26", mapCir.get("21"), LocalDate.of(2024, 11, 3)));
        carreras.add(new Carrera("27", mapCir.get("22"), LocalDate.of(2024, 11, 23)));
        carreras.add(new Carrera("28", mapCir.get("23"), LocalDate.of(2024, 11, 30)));
        carreras.add(new Carrera("29", mapCir.get("23"), LocalDate.of(2024, 12, 1)));
        carreras.add(new Carrera("30", mapCir.get("24"), LocalDate.of(2024, 12, 8)));

        return carreras;
    }

    public List<Equipo> cargarEquipos() {
        List<Equipo> equipos = new ArrayList<>();
        // Crea los equipos
        Equipo mclaren = new Equipo("1", "McLaren Mercedes", "Andrea Stella", "Reino Unido", 8, 666, new ArrayList<>());
        Equipo ferrari = new Equipo("2", "Ferrari", "Fred Vasseur", "Italia", 16, 652, new ArrayList<>());
        Equipo redBull = new Equipo("3", "Red Bull Racing Honda RBPT", "Christian Horner", "Austria", 6, 589, new ArrayList<>());
        Equipo mercedes = new Equipo("4", "Mercedes", "Toto Wolff", "Alemania", 7, 468, new ArrayList<>());
        Equipo astonMartin = new Equipo("5", "Aston Martin Aramco Mercedes", "Andy Cowell", "Reino Unido", 0, 94, new ArrayList<>());
        Equipo alpine = new Equipo("6", "Alpine Renault", "Oliver Oakes", "Francia", 2, 65, new ArrayList<>());
        Equipo haas = new Equipo("7", "Haas Ferrari", "Ayao Komatsu", "Estados Unidos", 0, 58, new ArrayList<>());
        Equipo rbHonda = new Equipo("8", "RB Honda RBPT", "Laurent Mekies", "Italia", 0, 46, new ArrayList<>());
        Equipo williams = new Equipo("9", "Williams Mercedes", "James Vowles", "Reino Unido", 9, 17, new ArrayList<>());
        Equipo sauber = new Equipo("10", "Kick Sauber Ferrari", "Jonathan Wheatley", "Suiza", 0, 4, new ArrayList<>());

        equipos.add(redBull);
        equipos.add(mclaren);
        equipos.add(ferrari);
        equipos.add(mercedes);
        equipos.add(astonMartin);
        equipos.add(alpine);
        equipos.add(haas);
        equipos.add(rbHonda);
        equipos.add(williams);
        equipos.add(sauber);
        return equipos;
    }

    public List<Piloto> cargarPilotos(List<Equipo> equipos, List<Carrera> carreras) {
        Map<String, Equipo> mapEq = new HashMap<>(); //Crea un mapa que relaciona el id en el String y el equipo
        for (Equipo eq : equipos) mapEq.put(eq.getId(), eq); /*Recorre el arreglo de equipo, por cada uno que recorre
        con el put ingresa al Mapa los datos del id que es un metodo de la Entidad Base, y eq el equipo*/

        Map<String, Carrera> mapCarreras = new HashMap<>();
        for (Carrera car: carreras) mapCarreras.put(car.getId(),car);

        List<Piloto> pilotos = new ArrayList<>();

        Map<Carrera, Piloto.Resultado> resultadosVerstappen = new HashMap<>();
        resultadosVerstappen.put(mapCarreras.get("1"), new Piloto.Resultado(1, 1, 26)); // Bahréin
        resultadosVerstappen.put(mapCarreras.get("2"), new Piloto.Resultado(1, 1, 25)); // Arabia Saudita
        resultadosVerstappen.put(mapCarreras.get("3"), new Piloto.Resultado(19, 0, 0)); // Australia
        resultadosVerstappen.put(mapCarreras.get("4"), new Piloto.Resultado(1, 1, 26)); // Japón
        resultadosVerstappen.put(mapCarreras.get("5"), new Piloto.Resultado(4, 1, 8)); // China Sprint
        resultadosVerstappen.put(mapCarreras.get("6"), new Piloto.Resultado(1, 1, 25)); // China
        resultadosVerstappen.put(mapCarreras.get("7"), new Piloto.Resultado(1, 1, 8)); // Miami Sprint
        resultadosVerstappen.put(mapCarreras.get("8"), new Piloto.Resultado(1, 2, 18)); // Miami
        resultadosVerstappen.put(mapCarreras.get("9"), new Piloto.Resultado(1, 1, 25)); // Emilia-Romaña
        resultadosVerstappen.put(mapCarreras.get("10"), new Piloto.Resultado(6, 6, 8)); // Mónaco
        resultadosVerstappen.put(mapCarreras.get("11"), new Piloto.Resultado(2, 1, 25)); // Canadá
        resultadosVerstappen.put(mapCarreras.get("12"), new Piloto.Resultado(2, 1, 25)); // España
        resultadosVerstappen.put(mapCarreras.get("13"), new Piloto.Resultado(1, 1, 8)); // Austria Sprint
        resultadosVerstappen.put(mapCarreras.get("14"), new Piloto.Resultado(1, 5, 10)); // Austria
        resultadosVerstappen.put(mapCarreras.get("15"), new Piloto.Resultado(4, 2, 18)); // Gran Bretaña
        resultadosVerstappen.put(mapCarreras.get("16"), new Piloto.Resultado(3, 5, 10)); // Hungría
        resultadosVerstappen.put(mapCarreras.get("17"), new Piloto.Resultado(11, 4, 12)); // Bélgica
        resultadosVerstappen.put(mapCarreras.get("18"), new Piloto.Resultado(2, 2, 18)); // Países Bajos
        resultadosVerstappen.put(mapCarreras.get("19"), new Piloto.Resultado(7, 6, 8)); // Italia
        resultadosVerstappen.put(mapCarreras.get("20"), new Piloto.Resultado(6, 5, 10)); // Azerbaiyán
        resultadosVerstappen.put(mapCarreras.get("21"), new Piloto.Resultado(2, 2, 18)); // Singapur
        resultadosVerstappen.put(mapCarreras.get("22"), new Piloto.Resultado(1, 1, 8)); // Estados Unidos Sprint
        resultadosVerstappen.put(mapCarreras.get("23"), new Piloto.Resultado(2, 3, 15)); // Estados Unidos
        resultadosVerstappen.put(mapCarreras.get("24"), new Piloto.Resultado(2, 6, 8)); // México
        resultadosVerstappen.put(mapCarreras.get("25"), new Piloto.Resultado(3, 3, 5)); // Brasil Sprint
        resultadosVerstappen.put(mapCarreras.get("26"), new Piloto.Resultado(17, 1, 26)); // Brasil
        resultadosVerstappen.put(mapCarreras.get("27"), new Piloto.Resultado(5, 5, 10)); // Las Vegas
        resultadosVerstappen.put(mapCarreras.get("28"), new Piloto.Resultado(8, 8, 1)); // Catar Sprint
        resultadosVerstappen.put(mapCarreras.get("29"), new Piloto.Resultado(2, 1, 25)); // Catar
        resultadosVerstappen.put(mapCarreras.get("30"), new Piloto.Resultado(4, 6, 8)); // Abu Dhabi

        // Red Bull
        Piloto p1 = new Piloto("1", "Max", "Verstappen", mapEq.get("3"), 26, "Países Bajos", 4, 216, 437, resultadosVerstappen);
        Map<Carrera, Piloto.Resultado> resultadosPerez = new HashMap<>();
        resultadosPerez.put(mapCarreras.get("1"), new Piloto.Resultado(5, 2, 18)); // Bahréin
        resultadosPerez.put(mapCarreras.get("2"), new Piloto.Resultado(3, 2, 18)); // Arabia Saudita
        resultadosPerez.put(mapCarreras.get("3"), new Piloto.Resultado(15, 5, 10)); // Australia
        resultadosPerez.put(mapCarreras.get("4"), new Piloto.Resultado(2, 2, 18)); // Japón
        resultadosPerez.put(mapCarreras.get("5"), new Piloto.Resultado(6, 3, 6)); // China Sprint
        resultadosPerez.put(mapCarreras.get("6"), new Piloto.Resultado(2, 3, 15)); // China
        resultadosPerez.put(mapCarreras.get("7"), new Piloto.Resultado(3, 3, 6)); // Miami Sprint
        resultadosPerez.put(mapCarreras.get("8"), new Piloto.Resultado(4, 4, 12)); // Miami
        resultadosPerez.put(mapCarreras.get("9"), new Piloto.Resultado(11, 9, 4)); // Emilia-Romaña
        resultadosPerez.put(mapCarreras.get("10"), new Piloto.Resultado(16, 0, 0)); // Mónaco
        resultadosPerez.put(mapCarreras.get("11"), new Piloto.Resultado(16, 0, 0)); // Canadá
        resultadosPerez.put(mapCarreras.get("12"), new Piloto.Resultado(11, 8, 4)); // España
        resultadosPerez.put(mapCarreras.get("13"), new Piloto.Resultado(8, 8, 1)); // Austria Sprint
        resultadosPerez.put(mapCarreras.get("14"), new Piloto.Resultado(1, 5, 6)); // Austria
        resultadosPerez.put(mapCarreras.get("15"), new Piloto.Resultado(19, 17, 0)); // Gran Bretaña
        resultadosPerez.put(mapCarreras.get("16"), new Piloto.Resultado(16, 7, 6)); // Hungría
        resultadosPerez.put(mapCarreras.get("17"), new Piloto.Resultado(2, 7, 7)); // Bélgica
        resultadosPerez.put(mapCarreras.get("18"), new Piloto.Resultado(5, 6, 8)); // Países Bajos
        resultadosPerez.put(mapCarreras.get("19"), new Piloto.Resultado(8, 8, 4)); // Italia
        resultadosPerez.put(mapCarreras.get("20"), new Piloto.Resultado(4, 17, 0)); // Azerbaiyán
        resultadosPerez.put(mapCarreras.get("21"), new Piloto.Resultado(13, 10, 1)); // Singapur
        resultadosPerez.put(mapCarreras.get("22"), new Piloto.Resultado(11, 9, 0)); // Estados Unidos Sprint
        resultadosPerez.put(mapCarreras.get("23"), new Piloto.Resultado(9, 7, 6)); // Estados Unidos
        resultadosPerez.put(mapCarreras.get("24"), new Piloto.Resultado(18, 17, 0)); // México
        resultadosPerez.put(mapCarreras.get("25"), new Piloto.Resultado(8, 8, 1)); // Brasil Sprint
        resultadosPerez.put(mapCarreras.get("26"), new Piloto.Resultado(12, 11, 0)); // Brasil
        resultadosPerez.put(mapCarreras.get("27"), new Piloto.Resultado(15, 10, 1)); // Las Vegas
        resultadosPerez.put(mapCarreras.get("28"), new Piloto.Resultado(19, 20, 0)); // Catar Sprint
        resultadosPerez.put(mapCarreras.get("29"), new Piloto.Resultado(9, 0, 0)); // Catar
        resultadosPerez.put(mapCarreras.get("30"), new Piloto.Resultado(10, 0, 0)); // Abu Dhabi
        Piloto p2 = new Piloto("2", "Sergio", "Pérez", mapEq.get("3"), 34, "México", 0, 285, 152, resultadosPerez);
        pilotos.add(p1);
        pilotos.add(p2);
        mapEq.get("3").getPilotos().add(p1);
        mapEq.get("3").getPilotos().add(p2);
        // McLaren
        Map<Carrera, Piloto.Resultado> resultadosNorris = new HashMap<>();
        resultadosNorris.put(mapCarreras.get("1"), new Piloto.Resultado(7, 6, 8));
        resultadosNorris.put(mapCarreras.get("2"), new Piloto.Resultado(6, 8, 4));
        resultadosNorris.put(mapCarreras.get("3"), new Piloto.Resultado(4, 3, 15));
        resultadosNorris.put(mapCarreras.get("4"), new Piloto.Resultado(3, 5, 10));
        resultadosNorris.put(mapCarreras.get("5"), new Piloto.Resultado(1, 6, 3));
        resultadosNorris.put(mapCarreras.get("6"), new Piloto.Resultado(4, 2, 18));
        resultadosNorris.put(mapCarreras.get("7"), new Piloto.Resultado(9, 0, 0)); // Miami Sprint
        resultadosNorris.put(mapCarreras.get("8"), new Piloto.Resultado(5, 1, 25));
        resultadosNorris.put(mapCarreras.get("9"), new Piloto.Resultado(2, 2, 18));
        resultadosNorris.put(mapCarreras.get("10"), new Piloto.Resultado(4, 4, 12));
        resultadosNorris.put(mapCarreras.get("11"), new Piloto.Resultado(3, 2, 18));
        resultadosNorris.put(mapCarreras.get("12"), new Piloto.Resultado(1, 2, 19));
        resultadosNorris.put(mapCarreras.get("13"), new Piloto.Resultado(2, 3, 6));
        resultadosNorris.put(mapCarreras.get("14"), new Piloto.Resultado(2, 20, 0));
        resultadosNorris.put(mapCarreras.get("15"), new Piloto.Resultado(3, 3, 15));
        resultadosNorris.put(mapCarreras.get("16"), new Piloto.Resultado(1, 2, 18));
        resultadosNorris.put(mapCarreras.get("17"), new Piloto.Resultado(4, 5, 10));
        resultadosNorris.put(mapCarreras.get("18"), new Piloto.Resultado(1, 1, 26));
        resultadosNorris.put(mapCarreras.get("19"), new Piloto.Resultado(1, 3, 16));
        resultadosNorris.put(mapCarreras.get("20"), new Piloto.Resultado(15, 4, 13));
        resultadosNorris.put(mapCarreras.get("21"), new Piloto.Resultado(1, 1, 25));
        resultadosNorris.put(mapCarreras.get("22"), new Piloto.Resultado(2, 3, 6));
        resultadosNorris.put(mapCarreras.get("23"), new Piloto.Resultado(1, 4, 12));
        resultadosNorris.put(mapCarreras.get("24"), new Piloto.Resultado(3, 2, 18));
        resultadosNorris.put(mapCarreras.get("25"), new Piloto.Resultado(2, 1, 8));
        resultadosNorris.put(mapCarreras.get("26"), new Piloto.Resultado(1, 6, 8));
        resultadosNorris.put(mapCarreras.get("27"), new Piloto.Resultado(6, 6, 9));
        resultadosNorris.put(mapCarreras.get("28"), new Piloto.Resultado(1, 2, 7));
        resultadosNorris.put(mapCarreras.get("29"), new Piloto.Resultado(3, 10, 2));
        resultadosNorris.put(mapCarreras.get("30"), new Piloto.Resultado(1, 1, 25));
        Piloto p3 = new Piloto("3", "Lando", "Norris", mapEq.get("1"), 25, "Reino Unido", 0, 139, 374, resultadosNorris);
        Map<Carrera, Piloto.Resultado> resultadosPiastri = new HashMap<>();
        resultadosPiastri.put(mapCarreras.get("1"), new Piloto.Resultado(8, 8, 4));
        resultadosPiastri.put(mapCarreras.get("2"), new Piloto.Resultado(5, 4, 12));
        resultadosPiastri.put(mapCarreras.get("3"), new Piloto.Resultado(18, 4, 12));
        resultadosPiastri.put(mapCarreras.get("4"), new Piloto.Resultado(6, 8, 4));
        resultadosPiastri.put(mapCarreras.get("5"), new Piloto.Resultado(8, 7, 2));
        resultadosPiastri.put(mapCarreras.get("6"), new Piloto.Resultado(5, 8, 4));
        resultadosPiastri.put(mapCarreras.get("7"), new Piloto.Resultado(6, 6, 3));
        resultadosPiastri.put(mapCarreras.get("8"), new Piloto.Resultado(6, 13, 0));
        resultadosPiastri.put(mapCarreras.get("9"), new Piloto.Resultado(5, 4, 12));
        resultadosPiastri.put(mapCarreras.get("10"), new Piloto.Resultado(2, 2, 18));
        resultadosPiastri.put(mapCarreras.get("11"), new Piloto.Resultado(4, 5, 10));
        resultadosPiastri.put(mapCarreras.get("12"), new Piloto.Resultado(9, 7, 6));
        resultadosPiastri.put(mapCarreras.get("13"), new Piloto.Resultado(3, 2, 7));
        resultadosPiastri.put(mapCarreras.get("14"), new Piloto.Resultado(7, 2, 18));
        resultadosPiastri.put(mapCarreras.get("15"), new Piloto.Resultado(5, 4, 12));
        resultadosPiastri.put(mapCarreras.get("16"), new Piloto.Resultado(2, 1, 25));
        resultadosPiastri.put(mapCarreras.get("17"), new Piloto.Resultado(5, 2, 18));
        resultadosPiastri.put(mapCarreras.get("18"), new Piloto.Resultado(3, 4, 12));
        resultadosPiastri.put(mapCarreras.get("19"), new Piloto.Resultado(2, 2, 18));
        resultadosPiastri.put(mapCarreras.get("20"), new Piloto.Resultado(2, 1, 25));
        resultadosPiastri.put(mapCarreras.get("21"), new Piloto.Resultado(5, 3, 15));
        resultadosPiastri.put(mapCarreras.get("22"), new Piloto.Resultado(16, 10, 0));
        resultadosPiastri.put(mapCarreras.get("23"), new Piloto.Resultado(5, 5, 10));
        resultadosPiastri.put(mapCarreras.get("24"), new Piloto.Resultado(17, 8, 4));
        resultadosPiastri.put(mapCarreras.get("25"), new Piloto.Resultado(1, 2, 7));
        resultadosPiastri.put(mapCarreras.get("26"), new Piloto.Resultado(8, 8, 4));
        resultadosPiastri.put(mapCarreras.get("27"), new Piloto.Resultado(8, 7, 6));
        resultadosPiastri.put(mapCarreras.get("28"), new Piloto.Resultado(2, 1, 8));
        resultadosPiastri.put(mapCarreras.get("29"), new Piloto.Resultado(4, 3, 15));
        resultadosPiastri.put(mapCarreras.get("30"), new Piloto.Resultado(2, 10, 1));
        Piloto p4 = new Piloto("4", "Oscar", "Piastri", mapEq.get("1"), 24, "Australia", 0, 50, 292, resultadosPiastri);
        pilotos.add(p3);
        pilotos.add(p4);
        mapEq.get("1").getPilotos().add(p3);
        mapEq.get("1").getPilotos().add(p4);
        // Ferrari
        Map<Carrera, Piloto.Resultado> resultadosLeclerc = new HashMap<>();
        resultadosLeclerc.put(mapCarreras.get("1"), new Piloto.Resultado(2, 4, 12));
        resultadosLeclerc.put(mapCarreras.get("2"), new Piloto.Resultado(2, 3, 16));
        resultadosLeclerc.put(mapCarreras.get("3"), new Piloto.Resultado(2, 2, 19));
        resultadosLeclerc.put(mapCarreras.get("4"), new Piloto.Resultado(8, 4, 12));
        resultadosLeclerc.put(mapCarreras.get("5"), new Piloto.Resultado(7, 4, 5));
        resultadosLeclerc.put(mapCarreras.get("6"), new Piloto.Resultado(6, 4, 12));
        resultadosLeclerc.put(mapCarreras.get("7"), new Piloto.Resultado(2, 2, 7));
        resultadosLeclerc.put(mapCarreras.get("8"), new Piloto.Resultado(2, 3, 15));
        resultadosLeclerc.put(mapCarreras.get("9"), new Piloto.Resultado(3, 3, 15));
        resultadosLeclerc.put(mapCarreras.get("10"), new Piloto.Resultado(1, 1, 25));
        resultadosLeclerc.put(mapCarreras.get("11"), new Piloto.Resultado(11, 0, 0));
        resultadosLeclerc.put(mapCarreras.get("12"), new Piloto.Resultado(5, 5, 10));
        resultadosLeclerc.put(mapCarreras.get("13"), new Piloto.Resultado(7, 7, 2));
        resultadosLeclerc.put(mapCarreras.get("14"), new Piloto.Resultado(6, 11, 0));
        resultadosLeclerc.put(mapCarreras.get("15"), new Piloto.Resultado(11, 14, 0));
        resultadosLeclerc.put(mapCarreras.get("16"), new Piloto.Resultado(6, 4, 12));
        resultadosLeclerc.put(mapCarreras.get("17"), new Piloto.Resultado(1, 3, 15));
        resultadosLeclerc.put(mapCarreras.get("18"), new Piloto.Resultado(6, 3, 15));
        resultadosLeclerc.put(mapCarreras.get("19"), new Piloto.Resultado(4, 1, 25));
        resultadosLeclerc.put(mapCarreras.get("20"), new Piloto.Resultado(1, 2, 18));
        resultadosLeclerc.put(mapCarreras.get("21"), new Piloto.Resultado(9, 5, 10));
        resultadosLeclerc.put(mapCarreras.get("22"), new Piloto.Resultado(4, 4, 5));
        resultadosLeclerc.put(mapCarreras.get("23"), new Piloto.Resultado(4, 1, 25));
        resultadosLeclerc.put(mapCarreras.get("24"), new Piloto.Resultado(4, 3, 16));
        resultadosLeclerc.put(mapCarreras.get("25"), new Piloto.Resultado(4, 4, 6));
        resultadosLeclerc.put(mapCarreras.get("26"), new Piloto.Resultado(6, 5, 10));
        resultadosLeclerc.put(mapCarreras.get("27"), new Piloto.Resultado(4, 4, 12));
        resultadosLeclerc.put(mapCarreras.get("28"), new Piloto.Resultado(5, 5, 4));
        resultadosLeclerc.put(mapCarreras.get("29"), new Piloto.Resultado(5, 2, 18));
        resultadosLeclerc.put(mapCarreras.get("30"), new Piloto.Resultado(19, 3, 15));
        Piloto p5 = new Piloto("5", "Charles", "Leclerc", mapEq.get("2"), 27, "Mónaco", 0, 161, 356, resultadosLeclerc);
        Map<Carrera, Piloto.Resultado> resultadosSainz = new HashMap<>();
        resultadosSainz.put(mapCarreras.get("1"), new Piloto.Resultado(4, 3, 15));
        resultadosSainz.put(mapCarreras.get("2"), new Piloto.Resultado(0, 0, 0));
        resultadosSainz.put(mapCarreras.get("3"), new Piloto.Resultado(12, 1, 25));
        resultadosSainz.put(mapCarreras.get("4"), new Piloto.Resultado(4, 3, 15));
        resultadosSainz.put(mapCarreras.get("5"), new Piloto.Resultado(5, 5, 4));
        resultadosSainz.put(mapCarreras.get("6"), new Piloto.Resultado(7, 5, 10));
        resultadosSainz.put(mapCarreras.get("7"), new Piloto.Resultado(5, 5, 4));
        resultadosSainz.put(mapCarreras.get("8"), new Piloto.Resultado(3, 5, 10));
        resultadosSainz.put(mapCarreras.get("9"), new Piloto.Resultado(4, 5, 10));
        resultadosSainz.put(mapCarreras.get("10"), new Piloto.Resultado(3, 3, 15));
        resultadosSainz.put(mapCarreras.get("11"), new Piloto.Resultado(12, 0, 0));
        resultadosSainz.put(mapCarreras.get("12"), new Piloto.Resultado(6, 6, 8));
        resultadosSainz.put(mapCarreras.get("13"), new Piloto.Resultado(5, 5, 4));
        resultadosSainz.put(mapCarreras.get("14"), new Piloto.Resultado(4, 3, 15));
        resultadosSainz.put(mapCarreras.get("15"), new Piloto.Resultado(7, 5, 11));
        resultadosSainz.put(mapCarreras.get("16"), new Piloto.Resultado(4, 6, 8));
        resultadosSainz.put(mapCarreras.get("17"), new Piloto.Resultado(7, 6, 8));
        resultadosSainz.put(mapCarreras.get("18"), new Piloto.Resultado(10, 5, 10));
        resultadosSainz.put(mapCarreras.get("19"), new Piloto.Resultado(5, 4, 12));
        resultadosSainz.put(mapCarreras.get("20"), new Piloto.Resultado(3, 18, 0));
        resultadosSainz.put(mapCarreras.get("21"), new Piloto.Resultado(10, 7, 6));
        resultadosSainz.put(mapCarreras.get("22"), new Piloto.Resultado(3, 2, 7));
        resultadosSainz.put(mapCarreras.get("23"), new Piloto.Resultado(3, 2, 18));
        resultadosSainz.put(mapCarreras.get("24"), new Piloto.Resultado(1, 1, 25));
        resultadosSainz.put(mapCarreras.get("25"), new Piloto.Resultado(5, 5, 4));
        resultadosSainz.put(mapCarreras.get("26"), new Piloto.Resultado(20, 0, 0));
        resultadosSainz.put(mapCarreras.get("27"), new Piloto.Resultado(2, 3, 15));
        resultadosSainz.put(mapCarreras.get("28"), new Piloto.Resultado(4, 4, 5));
        resultadosSainz.put(mapCarreras.get("29"), new Piloto.Resultado(7, 6, 8));
        resultadosSainz.put(mapCarreras.get("30"), new Piloto.Resultado(3, 2, 18));
        Piloto p6 = new Piloto("6", "Carlos", "Sainz", mapEq.get("2"), 30, "España", 0, 213, 290, resultadosSainz);
        pilotos.add(p5);
        pilotos.add(p6);
        mapEq.get("2").getPilotos().add(p5);
        mapEq.get("2").getPilotos().add(p6);
        // Mercedes
        Map<Carrera, Piloto.Resultado> resultadosRussell = new HashMap<>();
        resultadosRussell.put(mapCarreras.get("1"), new Piloto.Resultado(3, 5, 10));
        resultadosRussell.put(mapCarreras.get("2"), new Piloto.Resultado(7, 6, 8));
        resultadosRussell.put(mapCarreras.get("3"), new Piloto.Resultado(13, 17, 0));
        resultadosRussell.put(mapCarreras.get("4"), new Piloto.Resultado(9, 7, 6));
        resultadosRussell.put(mapCarreras.get("5"), new Piloto.Resultado(11, 8, 1));
        resultadosRussell.put(mapCarreras.get("6"), new Piloto.Resultado(8, 6, 8));
        resultadosRussell.put(mapCarreras.get("7"), new Piloto.Resultado(11, 12, 0));
        resultadosRussell.put(mapCarreras.get("8"), new Piloto.Resultado(7, 8, 4));
        resultadosRussell.put(mapCarreras.get("9"), new Piloto.Resultado(6, 7, 7));
        resultadosRussell.put(mapCarreras.get("10"), new Piloto.Resultado(5, 5, 10));
        resultadosRussell.put(mapCarreras.get("11"), new Piloto.Resultado(1, 3, 15));
        resultadosRussell.put(mapCarreras.get("12"), new Piloto.Resultado(4, 4, 12));
        resultadosRussell.put(mapCarreras.get("13"), new Piloto.Resultado(4, 4, 5));
        resultadosRussell.put(mapCarreras.get("14"), new Piloto.Resultado(3, 1, 25));
        resultadosRussell.put(mapCarreras.get("15"), new Piloto.Resultado(1, 0, 0));
        resultadosRussell.put(mapCarreras.get("16"), new Piloto.Resultado(17, 8, 5));
        resultadosRussell.put(mapCarreras.get("17"), new Piloto.Resultado(6, 0, 0));
        resultadosRussell.put(mapCarreras.get("18"), new Piloto.Resultado(4, 7, 6));
        resultadosRussell.put(mapCarreras.get("19"), new Piloto.Resultado(3, 7, 6));
        resultadosRussell.put(mapCarreras.get("20"), new Piloto.Resultado(5, 3, 15));
        resultadosRussell.put(mapCarreras.get("21"), new Piloto.Resultado(4, 4, 12));
        resultadosRussell.put(mapCarreras.get("22"), new Piloto.Resultado(5, 5, 4));
        resultadosRussell.put(mapCarreras.get("23"), new Piloto.Resultado(20, 6, 8));
        resultadosRussell.put(mapCarreras.get("24"), new Piloto.Resultado(5, 5, 10));
        resultadosRussell.put(mapCarreras.get("25"), new Piloto.Resultado(6, 6, 3));
        resultadosRussell.put(mapCarreras.get("26"), new Piloto.Resultado(2, 4, 12));
        resultadosRussell.put(mapCarreras.get("27"), new Piloto.Resultado(1, 1, 25));
        resultadosRussell.put(mapCarreras.get("28"), new Piloto.Resultado(3, 3, 6));
        resultadosRussell.put(mapCarreras.get("29"), new Piloto.Resultado(1, 4, 12));
        resultadosRussell.put(mapCarreras.get("30"), new Piloto.Resultado(6, 5, 10));
        Piloto p7 = new Piloto("7", "George", "Russell", mapEq.get("4"), 27, "Reino Unido", 0, 134, 245, resultadosRussell);
        Map<Carrera, Piloto.Resultado> resultadosHamilton = new HashMap<>();
        resultadosHamilton.put(mapCarreras.get("1"), new Piloto.Resultado(9, 7, 6));
        resultadosHamilton.put(mapCarreras.get("2"), new Piloto.Resultado(8, 9, 2));
        resultadosHamilton.put(mapCarreras.get("3"), new Piloto.Resultado(8, 0, 0));
        resultadosHamilton.put(mapCarreras.get("4"), new Piloto.Resultado(7, 9, 2));
        resultadosHamilton.put(mapCarreras.get("5"), new Piloto.Resultado(2, 2, 7));
        resultadosHamilton.put(mapCarreras.get("6"), new Piloto.Resultado(18, 9, 2));
        resultadosHamilton.put(mapCarreras.get("7"), new Piloto.Resultado(12, 16, 0));
        resultadosHamilton.put(mapCarreras.get("8"), new Piloto.Resultado(8, 6, 8));
        resultadosHamilton.put(mapCarreras.get("9"), new Piloto.Resultado(8, 6, 8));
        resultadosHamilton.put(mapCarreras.get("10"), new Piloto.Resultado(7, 7, 7));
        resultadosHamilton.put(mapCarreras.get("11"), new Piloto.Resultado(7, 4, 13));
        resultadosHamilton.put(mapCarreras.get("12"), new Piloto.Resultado(3, 3, 15));
        resultadosHamilton.put(mapCarreras.get("13"), new Piloto.Resultado(6, 6, 3));
        resultadosHamilton.put(mapCarreras.get("14"), new Piloto.Resultado(5, 4, 12));
        resultadosHamilton.put(mapCarreras.get("15"), new Piloto.Resultado(2, 1, 25));
        resultadosHamilton.put(mapCarreras.get("16"), new Piloto.Resultado(5, 3, 15));
        resultadosHamilton.put(mapCarreras.get("17"), new Piloto.Resultado(3, 1, 25));
        resultadosHamilton.put(mapCarreras.get("18"), new Piloto.Resultado(14, 8, 4));
        resultadosHamilton.put(mapCarreras.get("19"), new Piloto.Resultado(6, 5, 10));
        resultadosHamilton.put(mapCarreras.get("20"), new Piloto.Resultado(19, 9, 2));
        resultadosHamilton.put(mapCarreras.get("21"), new Piloto.Resultado(3, 6, 8));
        resultadosHamilton.put(mapCarreras.get("22"), new Piloto.Resultado(6, 6, 3));
        resultadosHamilton.put(mapCarreras.get("23"), new Piloto.Resultado(17, 0, 0));
        resultadosHamilton.put(mapCarreras.get("24"), new Piloto.Resultado(6, 4, 12));
        resultadosHamilton.put(mapCarreras.get("25"), new Piloto.Resultado(7, 7, 0));
        resultadosHamilton.put(mapCarreras.get("26"), new Piloto.Resultado(14, 10, 1));
        resultadosHamilton.put(mapCarreras.get("27"), new Piloto.Resultado(10, 2, 18));
        resultadosHamilton.put(mapCarreras.get("28"), new Piloto.Resultado(6, 6, 3));
        resultadosHamilton.put(mapCarreras.get("29"), new Piloto.Resultado(6, 12, 0));
        resultadosHamilton.put(mapCarreras.get("30"), new Piloto.Resultado(16, 4, 12));
        Piloto p8 = new Piloto("8", "Lewis", "Hamilton", mapEq.get("4"), 40, "Reino Unido", 7, 360, 223, resultadosHamilton);
        pilotos.add(p7);
        pilotos.add(p8);
        mapEq.get("4").getPilotos().add(p7);
        mapEq.get("4").getPilotos().add(p8);
        // Aston Martin
        Map<Carrera, Piloto.Resultado> resultadosAlonso = new HashMap<>();
        resultadosAlonso.put(mapCarreras.get("1"), new Piloto.Resultado(6, 9, 2));
        resultadosAlonso.put(mapCarreras.get("2"), new Piloto.Resultado(4, 5, 10));
        resultadosAlonso.put(mapCarreras.get("3"), new Piloto.Resultado(14, 8, 4));
        resultadosAlonso.put(mapCarreras.get("4"), new Piloto.Resultado(5, 6, 8));
        resultadosAlonso.put(mapCarreras.get("5"), new Piloto.Resultado(3, 20, 0));
        resultadosAlonso.put(mapCarreras.get("6"), new Piloto.Resultado(3, 7, 7));
        resultadosAlonso.put(mapCarreras.get("7"), new Piloto.Resultado(8, 17, 0));
        resultadosAlonso.put(mapCarreras.get("8"), new Piloto.Resultado(15, 9, 2));
        resultadosAlonso.put(mapCarreras.get("9"), new Piloto.Resultado(20, 19, 0));
        resultadosAlonso.put(mapCarreras.get("10"), new Piloto.Resultado(14, 11, 0));
        resultadosAlonso.put(mapCarreras.get("11"), new Piloto.Resultado(6, 6, 8));
        resultadosAlonso.put(mapCarreras.get("12"), new Piloto.Resultado(10, 12, 0));
        resultadosAlonso.put(mapCarreras.get("13"), new Piloto.Resultado(13, 15, 0));
        resultadosAlonso.put(mapCarreras.get("14"), new Piloto.Resultado(15, 18, 0));
        resultadosAlonso.put(mapCarreras.get("15"), new Piloto.Resultado(10, 8, 4));
        resultadosAlonso.put(mapCarreras.get("16"), new Piloto.Resultado(7, 11, 0));
        resultadosAlonso.put(mapCarreras.get("17"), new Piloto.Resultado(8, 8, 4));
        resultadosAlonso.put(mapCarreras.get("18"), new Piloto.Resultado(7, 10, 1));
        resultadosAlonso.put(mapCarreras.get("19"), new Piloto.Resultado(11, 11, 0));
        resultadosAlonso.put(mapCarreras.get("20"), new Piloto.Resultado(7, 6, 8));
        resultadosAlonso.put(mapCarreras.get("21"), new Piloto.Resultado(7, 8, 4));
        resultadosAlonso.put(mapCarreras.get("22"), new Piloto.Resultado(13, 18, 0));
        resultadosAlonso.put(mapCarreras.get("23"), new Piloto.Resultado(7, 13, 0));
        resultadosAlonso.put(mapCarreras.get("24"), new Piloto.Resultado(13, 0, 0));
        resultadosAlonso.put(mapCarreras.get("25"), new Piloto.Resultado(18, 18, 0));
        resultadosAlonso.put(mapCarreras.get("26"), new Piloto.Resultado(9, 14, 0));
        resultadosAlonso.put(mapCarreras.get("27"), new Piloto.Resultado(16, 11, 0));
        resultadosAlonso.put(mapCarreras.get("28"), new Piloto.Resultado(11, 11, 0));
        resultadosAlonso.put(mapCarreras.get("29"), new Piloto.Resultado(8, 7, 6));
        resultadosAlonso.put(mapCarreras.get("30"), new Piloto.Resultado(8, 9, 2));
        Piloto p9 = new Piloto("9", "Fernando", "Alonso", mapEq.get("5"), 43, "España", 2, 408, 70, resultadosAlonso);
        Map<Carrera, Piloto.Resultado> resultadosStroll = new HashMap<>();
        resultadosStroll.put(mapCarreras.get("1"), new Piloto.Resultado(12, 10, 1));
        resultadosStroll.put(mapCarreras.get("2"), new Piloto.Resultado(10, 0, 0));
        resultadosStroll.put(mapCarreras.get("3"), new Piloto.Resultado(10, 6, 8));
        resultadosStroll.put(mapCarreras.get("4"), new Piloto.Resultado(16, 12, 0));
        resultadosStroll.put(mapCarreras.get("5"), new Piloto.Resultado(15, 14, 0));
        resultadosStroll.put(mapCarreras.get("6"), new Piloto.Resultado(11, 15, 0));
        resultadosStroll.put(mapCarreras.get("7"), new Piloto.Resultado(7, 19, 0));
        resultadosStroll.put(mapCarreras.get("8"), new Piloto.Resultado(11, 17, 0));
        resultadosStroll.put(mapCarreras.get("9"), new Piloto.Resultado(13, 9, 2));
        resultadosStroll.put(mapCarreras.get("10"), new Piloto.Resultado(13, 14, 0));
        resultadosStroll.put(mapCarreras.get("11"), new Piloto.Resultado(9, 7, 6));
        resultadosStroll.put(mapCarreras.get("12"), new Piloto.Resultado(14, 14, 0));
        resultadosStroll.put(mapCarreras.get("13"), new Piloto.Resultado(12, 10, 0));
        resultadosStroll.put(mapCarreras.get("14"), new Piloto.Resultado(17, 13, 0));
        resultadosStroll.put(mapCarreras.get("15"), new Piloto.Resultado(8, 7, 6));
        resultadosStroll.put(mapCarreras.get("16"), new Piloto.Resultado(8, 10, 1));
        resultadosStroll.put(mapCarreras.get("17"), new Piloto.Resultado(15, 11, 0));
        resultadosStroll.put(mapCarreras.get("18"), new Piloto.Resultado(8, 13, 0));
        resultadosStroll.put(mapCarreras.get("19"), new Piloto.Resultado(17, 19, 0));
        resultadosStroll.put(mapCarreras.get("20"), new Piloto.Resultado(13, 19, 0));
        resultadosStroll.put(mapCarreras.get("21"), new Piloto.Resultado(17, 14, 0));
        resultadosStroll.put(mapCarreras.get("22"), new Piloto.Resultado(13, 13, 0));
        resultadosStroll.put(mapCarreras.get("23"), new Piloto.Resultado(13, 15, 0));
        resultadosStroll.put(mapCarreras.get("24"), new Piloto.Resultado(14, 11, 0));
        resultadosStroll.put(mapCarreras.get("25"), new Piloto.Resultado(19, 19, 0));
        resultadosStroll.put(mapCarreras.get("26"), new Piloto.Resultado(10, 0, 0));
        resultadosStroll.put(mapCarreras.get("27"), new Piloto.Resultado(18, 15, 0));
        resultadosStroll.put(mapCarreras.get("28"), new Piloto.Resultado(14, 13, 0));
        resultadosStroll.put(mapCarreras.get("29"), new Piloto.Resultado(15, 0, 0));
        resultadosStroll.put(mapCarreras.get("30"), new Piloto.Resultado(13, 14, 0));
        Piloto p10 = new Piloto("10", "Lance", "Stroll", mapEq.get("5"), 26, "Canadá", 0, 173, 24, resultadosStroll);
        pilotos.add(p9);
        pilotos.add(p10);
        mapEq.get("5").getPilotos().add(p9);
        mapEq.get("5").getPilotos().add(p10);
        // Alpine
        Map<Carrera, Piloto.Resultado> resultadosOcon = new HashMap<>();
        resultadosOcon.put(mapCarreras.get("1"), new Piloto.Resultado(19, 17, 0));
        resultadosOcon.put(mapCarreras.get("2"), new Piloto.Resultado(17, 13, 0));
        resultadosOcon.put(mapCarreras.get("3"), new Piloto.Resultado(6, 16, 0));
        resultadosOcon.put(mapCarreras.get("4"), new Piloto.Resultado(15, 15, 0));
        resultadosOcon.put(mapCarreras.get("5"), new Piloto.Resultado(13, 17, 0));
        resultadosOcon.put(mapCarreras.get("6"), new Piloto.Resultado(13, 11, 0));
        resultadosOcon.put(mapCarreras.get("7"), new Piloto.Resultado(13, 13, 0));
        resultadosOcon.put(mapCarreras.get("8"), new Piloto.Resultado(13, 10, 1));
        resultadosOcon.put(mapCarreras.get("9"), new Piloto.Resultado(12, 14, 0));
        resultadosOcon.put(mapCarreras.get("10"), new Piloto.Resultado(11, 0, 0));
        resultadosOcon.put(mapCarreras.get("11"), new Piloto.Resultado(18, 10, 1));
        resultadosOcon.put(mapCarreras.get("12"), new Piloto.Resultado(8, 10, 1));
        resultadosOcon.put(mapCarreras.get("13"), new Piloto.Resultado(11, 8, 0));
        resultadosOcon.put(mapCarreras.get("14"), new Piloto.Resultado(10, 12, 0));
        resultadosOcon.put(mapCarreras.get("15"), new Piloto.Resultado(18, 16, 0));
        resultadosOcon.put(mapCarreras.get("16"), new Piloto.Resultado(19, 18, 0));
        resultadosOcon.put(mapCarreras.get("17"), new Piloto.Resultado(9, 9, 2));
        resultadosOcon.put(mapCarreras.get("18"), new Piloto.Resultado(15, 15, 0));
        resultadosOcon.put(mapCarreras.get("19"), new Piloto.Resultado(15, 14, 0));
        resultadosOcon.put(mapCarreras.get("20"), new Piloto.Resultado(20, 15, 0));
        resultadosOcon.put(mapCarreras.get("21"), new Piloto.Resultado(15, 13, 0));
        resultadosOcon.put(mapCarreras.get("22"), new Piloto.Resultado(14, 14, 0));
        resultadosOcon.put(mapCarreras.get("23"), new Piloto.Resultado(12, 18, 0));
        resultadosOcon.put(mapCarreras.get("24"), new Piloto.Resultado(20, 13, 0));
        resultadosOcon.put(mapCarreras.get("25"), new Piloto.Resultado(13, 13, 0));
        resultadosOcon.put(mapCarreras.get("26"), new Piloto.Resultado(4, 2, 18));
        resultadosOcon.put(mapCarreras.get("27"), new Piloto.Resultado(11, 17, 0));
        resultadosOcon.put(mapCarreras.get("28"), new Piloto.Resultado(17, 14, 0));
        resultadosOcon.put(mapCarreras.get("29"), new Piloto.Resultado(20, 0, 0));
        resultadosOcon.put(mapCarreras.get("30"), new Piloto.Resultado(0, 0, 0));
        Piloto p11 = new Piloto("11", "Esteban", "Ocon", mapEq.get("6"), 28, "Francia", 0, 165, 23, resultadosOcon);
        Map<Carrera, Piloto.Resultado> resultadosGasly = new HashMap<>();
        resultadosGasly.put(mapCarreras.get("1"), new Piloto.Resultado(20, 18, 0));
        resultadosGasly.put(mapCarreras.get("2"), new Piloto.Resultado(18, 0, 0));
        resultadosGasly.put(mapCarreras.get("3"), new Piloto.Resultado(16, 13, 0));
        resultadosGasly.put(mapCarreras.get("4"), new Piloto.Resultado(17, 16, 0));
        resultadosGasly.put(mapCarreras.get("5"), new Piloto.Resultado(16, 15, 0));
        resultadosGasly.put(mapCarreras.get("6"), new Piloto.Resultado(15, 13, 0));
        resultadosGasly.put(mapCarreras.get("7"), new Piloto.Resultado(12, 12, 0));
        resultadosGasly.put(mapCarreras.get("8"), new Piloto.Resultado(12, 12, 0));
        resultadosGasly.put(mapCarreras.get("9"), new Piloto.Resultado(15, 16, 0));
        resultadosGasly.put(mapCarreras.get("10"), new Piloto.Resultado(10, 10, 1));
        resultadosGasly.put(mapCarreras.get("11"), new Piloto.Resultado(15, 9, 2));
        resultadosGasly.put(mapCarreras.get("12"), new Piloto.Resultado(7, 9, 2));
        resultadosGasly.put(mapCarreras.get("13"), new Piloto.Resultado(9, 12, 0));
        resultadosGasly.put(mapCarreras.get("14"), new Piloto.Resultado(13, 10, 1));
        resultadosGasly.put(mapCarreras.get("15"), new Piloto.Resultado(19, 0, 0));
        resultadosGasly.put(mapCarreras.get("16"), new Piloto.Resultado(20, 0, 0));
        resultadosGasly.put(mapCarreras.get("17"), new Piloto.Resultado(12, 13, 0));
        resultadosGasly.put(mapCarreras.get("18"), new Piloto.Resultado(9, 9, 2));
        resultadosGasly.put(mapCarreras.get("19"), new Piloto.Resultado(14, 15, 0));
        resultadosGasly.put(mapCarreras.get("20"), new Piloto.Resultado(18, 12, 0));
        resultadosGasly.put(mapCarreras.get("21"), new Piloto.Resultado(18, 17, 0));
        resultadosGasly.put(mapCarreras.get("22"), new Piloto.Resultado(13, 13, 0));
        resultadosGasly.put(mapCarreras.get("23"), new Piloto.Resultado(6, 12, 0));
        resultadosGasly.put(mapCarreras.get("24"), new Piloto.Resultado(8, 10, 1));
        resultadosGasly.put(mapCarreras.get("25"), new Piloto.Resultado(7, 7, 2));
        resultadosGasly.put(mapCarreras.get("26"), new Piloto.Resultado(13, 3, 15));
        resultadosGasly.put(mapCarreras.get("27"), new Piloto.Resultado(3, 0, 0));
        resultadosGasly.put(mapCarreras.get("28"), new Piloto.Resultado(8, 9, 0));
        resultadosGasly.put(mapCarreras.get("29"), new Piloto.Resultado(11, 5, 10));
        resultadosGasly.put(mapCarreras.get("30"), new Piloto.Resultado(5, 7, 6));
        Piloto p12 = new Piloto("12", "Pierre", "Gasly", mapEq.get("6"), 29, "Francia", 0, 158, 42, resultadosGasly);
        Map<Carrera, Piloto.Resultado> resultadosDoohan = new HashMap<>();
        Piloto p13 = new Piloto("13", "Jack", "Doohan", mapEq.get("6"), 22, "Australia", 0, 11, 0, resultadosDoohan);
        pilotos.add(p11);
        pilotos.add(p12);
        pilotos.add(p13);
        mapEq.get("6").getPilotos().add(p11);
        mapEq.get("6").getPilotos().add(p12);
        mapEq.get("6").getPilotos().add(p13);
        // Haas
        Map<Carrera, Piloto.Resultado> resultadosBearman = new HashMap<>();
        resultadosBearman.put(mapCarreras.get("1"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("2"), new Piloto.Resultado(11, 7, 6));
        resultadosBearman.put(mapCarreras.get("3"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("4"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("5"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("6"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("7"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("8"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("9"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("10"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("11"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("12"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("13"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("14"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("15"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("16"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("17"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("18"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("19"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("20"), new Piloto.Resultado(10, 10, 1));
        resultadosBearman.put(mapCarreras.get("21"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("22"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("23"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("25"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("26"), new Piloto.Resultado(15, 12, 0));
        resultadosBearman.put(mapCarreras.get("27"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("28"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("29"), new Piloto.Resultado(0, 0, 0));
        resultadosBearman.put(mapCarreras.get("30"), new Piloto.Resultado(0, 0, 0));
        Piloto p14 = new Piloto("14", "Oliver", "Bearman", mapEq.get("7"), 19, "Reino Unido", 0, 14, 7, resultadosBearman);
        Map<Carrera, Piloto.Resultado> resultadosMagnussen = new HashMap<>();
        resultadosMagnussen.put(mapCarreras.get("1"), new Piloto.Resultado(15, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("2"), new Piloto.Resultado(13, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("3"), new Piloto.Resultado(3, 10, 1));
        resultadosMagnussen.put(mapCarreras.get("4"), new Piloto.Resultado(18, 13, 0));
        resultadosMagnussen.put(mapCarreras.get("5"), new Piloto.Resultado(10, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("6"), new Piloto.Resultado(17, 16, 0));
        resultadosMagnussen.put(mapCarreras.get("7"), new Piloto.Resultado(16, 16, 0));
        resultadosMagnussen.put(mapCarreras.get("8"), new Piloto.Resultado(18, 19, 0));
        resultadosMagnussen.put(mapCarreras.get("9"), new Piloto.Resultado(18, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("10"), new Piloto.Resultado(20, 0, 0));
        resultadosMagnussen.put(mapCarreras.get("11"), new Piloto.Resultado(14, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("12"), new Piloto.Resultado(16, 17, 0));
        resultadosMagnussen.put(mapCarreras.get("13"), new Piloto.Resultado(19, 17, 0));
        resultadosMagnussen.put(mapCarreras.get("14"), new Piloto.Resultado(12, 8, 4));
        resultadosMagnussen.put(mapCarreras.get("15"), new Piloto.Resultado(17, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("16"), new Piloto.Resultado(15, 15, 0));
        resultadosMagnussen.put(mapCarreras.get("17"), new Piloto.Resultado(17, 14, 0));
        resultadosMagnussen.put(mapCarreras.get("18"), new Piloto.Resultado(20, 18, 0));
        resultadosMagnussen.put(mapCarreras.get("19"), new Piloto.Resultado(13, 10, 1));
        resultadosMagnussen.put(mapCarreras.get("20"), new Piloto.Resultado(0, 0, 0));
        resultadosMagnussen.put(mapCarreras.get("21"), new Piloto.Resultado(14, 19, 0));
        resultadosMagnussen.put(mapCarreras.get("22"), new Piloto.Resultado(7, 7, 2));
        resultadosMagnussen.put(mapCarreras.get("23"), new Piloto.Resultado(8, 11, 0));
        resultadosMagnussen.put(mapCarreras.get("24"), new Piloto.Resultado(7, 7, 6));
        resultadosMagnussen.put(mapCarreras.get("25"), new Piloto.Resultado(0, 0, 0));
        resultadosMagnussen.put(mapCarreras.get("26"), new Piloto.Resultado(0, 0, 0));
        resultadosMagnussen.put(mapCarreras.get("27"), new Piloto.Resultado(12, 12, 0));
        resultadosMagnussen.put(mapCarreras.get("28"), new Piloto.Resultado(15, 10, 0));
        resultadosMagnussen.put(mapCarreras.get("29"), new Piloto.Resultado(10, 9, 2));
        resultadosMagnussen.put(mapCarreras.get("30"), new Piloto.Resultado(14, 16, 0));
        Piloto p15 = new Piloto("15", "Kevin", "Magnussen", mapEq.get("7"), 32, "Dinamarca", 0, 187, 16, resultadosMagnussen);
        Map<Carrera, Piloto.Resultado> resultadosHulkenberg = new HashMap<>();
        resultadosHulkenberg.put(mapCarreras.get("1"), new Piloto.Resultado(10, 16, 0));
        resultadosHulkenberg.put(mapCarreras.get("2"), new Piloto.Resultado(15, 10, 1));
        resultadosHulkenberg.put(mapCarreras.get("3"), new Piloto.Resultado(9, 9, 2));
        resultadosHulkenberg.put(mapCarreras.get("4"), new Piloto.Resultado(12, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("5"), new Piloto.Resultado(13, 19, 0));
        resultadosHulkenberg.put(mapCarreras.get("6"), new Piloto.Resultado(9, 10, 1));
        resultadosHulkenberg.put(mapCarreras.get("7"), new Piloto.Resultado(7, 7, 2));
        resultadosHulkenberg.put(mapCarreras.get("8"), new Piloto.Resultado(9, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("9"), new Piloto.Resultado(10, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("10"), new Piloto.Resultado(19, 0, 0));
        resultadosHulkenberg.put(mapCarreras.get("11"), new Piloto.Resultado(17, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("12"), new Piloto.Resultado(13, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("13"), new Piloto.Resultado(11, 9, 0));
        resultadosHulkenberg.put(mapCarreras.get("14"), new Piloto.Resultado(9, 6, 8));
        resultadosHulkenberg.put(mapCarreras.get("15"), new Piloto.Resultado(6, 6, 8));
        resultadosHulkenberg.put(mapCarreras.get("16"), new Piloto.Resultado(11, 13, 0));
        resultadosHulkenberg.put(mapCarreras.get("17"), new Piloto.Resultado(16, 18, 0));
        resultadosHulkenberg.put(mapCarreras.get("18"), new Piloto.Resultado(12, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("19"), new Piloto.Resultado(10, 17, 0));
        resultadosHulkenberg.put(mapCarreras.get("20"), new Piloto.Resultado(12, 11, 0));
        resultadosHulkenberg.put(mapCarreras.get("21"), new Piloto.Resultado(6, 9, 2));
        resultadosHulkenberg.put(mapCarreras.get("22"), new Piloto.Resultado(8, 8, 1));
        resultadosHulkenberg.put(mapCarreras.get("23"), new Piloto.Resultado(11, 8, 4));
        resultadosHulkenberg.put(mapCarreras.get("24"), new Piloto.Resultado(10, 9, 2));
        resultadosHulkenberg.put(mapCarreras.get("25"), new Piloto.Resultado(20, 0, 0));
        resultadosHulkenberg.put(mapCarreras.get("26"), new Piloto.Resultado(18, 0, 0));
        resultadosHulkenberg.put(mapCarreras.get("27"), new Piloto.Resultado(9, 8, 4));
        resultadosHulkenberg.put(mapCarreras.get("28"), new Piloto.Resultado(9, 7, 2));
        resultadosHulkenberg.put(mapCarreras.get("29"), new Piloto.Resultado(18, 0, 0));
        resultadosHulkenberg.put(mapCarreras.get("30"), new Piloto.Resultado(7, 8, 4));
        Piloto p16 = new Piloto("16", "Nico", "Hulkenberg", mapEq.get("7"), 37, "Alemania", 0, 248, 41, resultadosHulkenberg);
        pilotos.add(p14);
        pilotos.add(p15);
        pilotos.add(p16);
        mapEq.get("7").getPilotos().add(p14);
        mapEq.get("7").getPilotos().add(p15);
        mapEq.get("7").getPilotos().add(p16);
        // RB Honda RBPT
        Map<Carrera, Piloto.Resultado> resultadosTsunoda = new HashMap<>();
        resultadosTsunoda.put(mapCarreras.get("1"), new Piloto.Resultado(11, 14, 0));
        resultadosTsunoda.put(mapCarreras.get("2"), new Piloto.Resultado(9, 15, 0));
        resultadosTsunoda.put(mapCarreras.get("3"), new Piloto.Resultado(7, 7, 6));
        resultadosTsunoda.put(mapCarreras.get("4"), new Piloto.Resultado(10, 10, 1));
        resultadosTsunoda.put(mapCarreras.get("5"), new Piloto.Resultado(19, 16, 0));
        resultadosTsunoda.put(mapCarreras.get("6"), new Piloto.Resultado(19, 0, 0));
        resultadosTsunoda.put(mapCarreras.get("7"), new Piloto.Resultado(8, 8, 1));
        resultadosTsunoda.put(mapCarreras.get("8"), new Piloto.Resultado(10, 7, 6));
        resultadosTsunoda.put(mapCarreras.get("9"), new Piloto.Resultado(7, 10, 1));
        resultadosTsunoda.put(mapCarreras.get("10"), new Piloto.Resultado(8, 8, 4));
        resultadosTsunoda.put(mapCarreras.get("11"), new Piloto.Resultado(8, 14, 0));
        resultadosTsunoda.put(mapCarreras.get("12"), new Piloto.Resultado(17, 19, 0));
        resultadosTsunoda.put(mapCarreras.get("13"), new Piloto.Resultado(14, 13, 0));
        resultadosTsunoda.put(mapCarreras.get("14"), new Piloto.Resultado(14, 14, 0));
        resultadosTsunoda.put(mapCarreras.get("15"), new Piloto.Resultado(13, 10, 1));
        resultadosTsunoda.put(mapCarreras.get("16"), new Piloto.Resultado(10, 9, 2));
        resultadosTsunoda.put(mapCarreras.get("17"), new Piloto.Resultado(20, 16, 0));
        resultadosTsunoda.put(mapCarreras.get("18"), new Piloto.Resultado(11, 17, 0));
        resultadosTsunoda.put(mapCarreras.get("19"), new Piloto.Resultado(16, 0, 0));
        resultadosTsunoda.put(mapCarreras.get("20"), new Piloto.Resultado(11, 0, 0));
        resultadosTsunoda.put(mapCarreras.get("21"), new Piloto.Resultado(8, 12, 0));
        resultadosTsunoda.put(mapCarreras.get("22"), new Piloto.Resultado(12, 12, 0));
        resultadosTsunoda.put(mapCarreras.get("23"), new Piloto.Resultado(10, 14, 0));
        resultadosTsunoda.put(mapCarreras.get("24"), new Piloto.Resultado(11, 0, 0));
        resultadosTsunoda.put(mapCarreras.get("25"), new Piloto.Resultado(15, 15, 0));
        resultadosTsunoda.put(mapCarreras.get("26"), new Piloto.Resultado(3, 7, 6));
        resultadosTsunoda.put(mapCarreras.get("27"), new Piloto.Resultado(7, 9, 2));
        resultadosTsunoda.put(mapCarreras.get("28"), new Piloto.Resultado(16, 17, 0));
        resultadosTsunoda.put(mapCarreras.get("29"), new Piloto.Resultado(14, 13, 0));
        resultadosTsunoda.put(mapCarreras.get("30"), new Piloto.Resultado(11, 12, 0));
        Piloto p17 = new Piloto("17", "Yuki", "Tsunoda", mapEq.get("8"), 24, "Japón", 0, 94, 30, resultadosTsunoda);
        Map<Carrera, Piloto.Resultado> resultadosRicciardo = new HashMap<>();
        resultadosRicciardo.put(mapCarreras.get("1"), new Piloto.Resultado(14, 13, 0));
        resultadosRicciardo.put(mapCarreras.get("2"), new Piloto.Resultado(14, 16, 0));
        resultadosRicciardo.put(mapCarreras.get("3"), new Piloto.Resultado(1, 12, 0));
        resultadosRicciardo.put(mapCarreras.get("4"), new Piloto.Resultado(11, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("5"), new Piloto.Resultado(14, 11, 0));
        resultadosRicciardo.put(mapCarreras.get("6"), new Piloto.Resultado(12,0, 0));
        resultadosRicciardo.put(mapCarreras.get("7"), new Piloto.Resultado(4, 4, 5));
        resultadosRicciardo.put(mapCarreras.get("8"), new Piloto.Resultado(20, 15, 0));
        resultadosRicciardo.put(mapCarreras.get("9"), new Piloto.Resultado(9, 13, 0));
        resultadosRicciardo.put(mapCarreras.get("10"), new Piloto.Resultado(12, 12, 0));
        resultadosRicciardo.put(mapCarreras.get("11"), new Piloto.Resultado(5, 8, 4));
        resultadosRicciardo.put(mapCarreras.get("12"), new Piloto.Resultado(18, 15, 0));
        resultadosRicciardo.put(mapCarreras.get("13"), new Piloto.Resultado(16, 14, 0));
        resultadosRicciardo.put(mapCarreras.get("14"), new Piloto.Resultado(11, 9, 2));
        resultadosRicciardo.put(mapCarreras.get("15"), new Piloto.Resultado(15, 13, 0));
        resultadosRicciardo.put(mapCarreras.get("16"), new Piloto.Resultado(9, 12, 0));
        resultadosRicciardo.put(mapCarreras.get("17"), new Piloto.Resultado(13, 10, 1));
        resultadosRicciardo.put(mapCarreras.get("18"), new Piloto.Resultado(13, 12, 0));
        resultadosRicciardo.put(mapCarreras.get("19"), new Piloto.Resultado(12, 13, 0));
        resultadosRicciardo.put(mapCarreras.get("20"), new Piloto.Resultado(14, 13, 0));
        resultadosRicciardo.put(mapCarreras.get("21"), new Piloto.Resultado(16, 18, 0));
        resultadosRicciardo.put(mapCarreras.get("22"), new Piloto.Resultado(11, 11, 0));
        resultadosRicciardo.put(mapCarreras.get("23"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("24"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("25"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("26"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("27"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("28"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("29"), new Piloto.Resultado(0, 0, 0));
        resultadosRicciardo.put(mapCarreras.get("30"), new Piloto.Resultado(0, 0, 0));
        Piloto p18 = new Piloto("18", "Daniel", "Ricciardo", mapEq.get("8"), 35, "Australia", 0, 266, 12,resultadosRicciardo);
        Map<Carrera, Piloto.Resultado> resultadosLawson = new HashMap<>();
        resultadosLawson.put(mapCarreras.get("1"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("2"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("3"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("4"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("5"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("6"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("7"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("8"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("9"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("10"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("11"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("12"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("13"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("14"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("15"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("16"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("17"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("18"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("19"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("20"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("21"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("22"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("23"), new Piloto.Resultado(19, 9, 2));
        resultadosLawson.put(mapCarreras.get("24"), new Piloto.Resultado(12, 16, 0));
        resultadosLawson.put(mapCarreras.get("25"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("26"), new Piloto.Resultado(5, 9, 2));
        resultadosLawson.put(mapCarreras.get("27"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("28"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("29"), new Piloto.Resultado(0, 0, 0));
        resultadosLawson.put(mapCarreras.get("30"), new Piloto.Resultado(0, 0, 0));
        Piloto p19 = new Piloto("19", "Liam", "Lawson", mapEq.get("8"), 23, "Nueva Zelanda", 0, 18, 4, resultadosLawson);
        pilotos.add(p17);
        pilotos.add(p18);
        pilotos.add(p19);
        mapEq.get("8").getPilotos().add(p17);
        mapEq.get("8").getPilotos().add(p18);
        mapEq.get("8").getPilotos().add(p19);
        // Williams
        Map<Carrera, Piloto.Resultado> resultadosColapinto = new HashMap<>();
        resultadosColapinto.put(mapCarreras.get("1"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("2"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("3"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("4"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("5"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("6"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("7"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("8"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("9"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("10"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("11"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("12"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("13"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("14"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("15"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("16"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("17"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("18"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("19"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("20"), new Piloto.Resultado(8, 8, 4));
        resultadosColapinto.put(mapCarreras.get("21"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("22"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("23"), new Piloto.Resultado(15, 10, 1));
        resultadosColapinto.put(mapCarreras.get("25"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("26"), new Piloto.Resultado(15, 12, 0));
        resultadosColapinto.put(mapCarreras.get("27"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("28"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("29"), new Piloto.Resultado(0, 0, 0));
        resultadosColapinto.put(mapCarreras.get("30"), new Piloto.Resultado(0, 0, 0));
        Piloto p20 = new Piloto("20", "Franco", "Colapinto", mapEq.get("9"), 21, "Argentina", 0, 10, 5, resultadosColapinto);
        Map<Carrera, Piloto.Resultado> resultadosSargeant = new HashMap<>();
        resultadosSargeant.put(mapCarreras.get("1"), new Piloto.Resultado(18, 20, 0));
        resultadosSargeant.put(mapCarreras.get("2"), new Piloto.Resultado(19, 14, 0));
        resultadosSargeant.put(mapCarreras.get("3"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("4"), new Piloto.Resultado(19, 17, 0));
        resultadosSargeant.put(mapCarreras.get("5"), new Piloto.Resultado(20, 18, 0));
        resultadosSargeant.put(mapCarreras.get("6"), new Piloto.Resultado(20, 17, 0));
        resultadosSargeant.put(mapCarreras.get("7"), new Piloto.Resultado(18, 18, 0));
        resultadosSargeant.put(mapCarreras.get("8"), new Piloto.Resultado(17, 0, 0));
        resultadosSargeant.put(mapCarreras.get("9"), new Piloto.Resultado(19, 17, 0));
        resultadosSargeant.put(mapCarreras.get("10"), new Piloto.Resultado(15, 15, 0));
        resultadosSargeant.put(mapCarreras.get("11"), new Piloto.Resultado(13, 0, 0));
        resultadosSargeant.put(mapCarreras.get("12"), new Piloto.Resultado(19, 20, 0));
        resultadosSargeant.put(mapCarreras.get("13"), new Piloto.Resultado(15, 16, 0));
        resultadosSargeant.put(mapCarreras.get("14"), new Piloto.Resultado(19, 19, 0));
        resultadosSargeant.put(mapCarreras.get("15"), new Piloto.Resultado(12, 11, 0));
        resultadosSargeant.put(mapCarreras.get("16"), new Piloto.Resultado(14, 17, 0));
        resultadosSargeant.put(mapCarreras.get("17"), new Piloto.Resultado(18, 17, 0));
        resultadosSargeant.put(mapCarreras.get("18"), new Piloto.Resultado(18, 16, 0));
        resultadosSargeant.put(mapCarreras.get("19"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("20"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("21"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("22"), new Piloto.Resultado(18, 18, 0));
        resultadosSargeant.put(mapCarreras.get("23"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("24"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("25"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("26"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("27"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("28"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("29"), new Piloto.Resultado(0, 0, 0));
        resultadosSargeant.put(mapCarreras.get("30"), new Piloto.Resultado(0, 0, 0));
        Piloto p21 = new Piloto("21", "Logan", "Sargeant", mapEq.get("9"), 24, "EE.UU", 0, 41, 0, resultadosSargeant);
        Map<Carrera, Piloto.Resultado> resultadosAlbon = new HashMap<>();
        resultadosAlbon.put(mapCarreras.get("1"), new Piloto.Resultado(13, 15, 0));
        resultadosAlbon.put(mapCarreras.get("2"), new Piloto.Resultado(12, 11, 0));
        resultadosAlbon.put(mapCarreras.get("3"), new Piloto.Resultado(11, 11, 0));
        resultadosAlbon.put(mapCarreras.get("4"), new Piloto.Resultado(14, 0, 0));
        resultadosAlbon.put(mapCarreras.get("5"), new Piloto.Resultado(18, 17, 0));
        resultadosAlbon.put(mapCarreras.get("6"), new Piloto.Resultado(14, 12, 0));
        resultadosAlbon.put(mapCarreras.get("7"), new Piloto.Resultado(17, 17, 0));
        resultadosAlbon.put(mapCarreras.get("8"), new Piloto.Resultado(14, 18, 0));
        resultadosAlbon.put(mapCarreras.get("9"), new Piloto.Resultado(14, 0, 0));
        resultadosAlbon.put(mapCarreras.get("10"), new Piloto.Resultado(9, 9, 2));
        resultadosAlbon.put(mapCarreras.get("11"), new Piloto.Resultado(10, 0, 0));
        resultadosAlbon.put(mapCarreras.get("12"), new Piloto.Resultado(20, 18, 0));
        resultadosAlbon.put(mapCarreras.get("13"), new Piloto.Resultado(17, 17, 0));
        resultadosAlbon.put(mapCarreras.get("14"), new Piloto.Resultado(16, 15, 0));
        resultadosAlbon.put(mapCarreras.get("15"), new Piloto.Resultado(9, 9, 2));
        resultadosAlbon.put(mapCarreras.get("16"), new Piloto.Resultado(13, 14, 0));
        resultadosAlbon.put(mapCarreras.get("17"), new Piloto.Resultado(10, 12, 0));
        resultadosAlbon.put(mapCarreras.get("18"), new Piloto.Resultado(19, 14, 0));
        resultadosAlbon.put(mapCarreras.get("19"), new Piloto.Resultado(9, 9, 2));
        resultadosAlbon.put(mapCarreras.get("20"), new Piloto.Resultado(9, 7, 6));
        resultadosAlbon.put(mapCarreras.get("21"), new Piloto.Resultado(11, 0, 0));
        resultadosAlbon.put(mapCarreras.get("22"), new Piloto.Resultado(17, 17, 0));
        resultadosAlbon.put(mapCarreras.get("23"), new Piloto.Resultado(14, 16, 0));
        resultadosAlbon.put(mapCarreras.get("24"), new Piloto.Resultado(9, 0, 0));
        resultadosAlbon.put(mapCarreras.get("25"), new Piloto.Resultado(10, 10, 0));
        resultadosAlbon.put(mapCarreras.get("26"), new Piloto.Resultado(7, 0, 0));
        resultadosAlbon.put(mapCarreras.get("27"), new Piloto.Resultado(17, 0, 0));
        resultadosAlbon.put(mapCarreras.get("28"), new Piloto.Resultado(12, 15, 0));
        resultadosAlbon.put(mapCarreras.get("29"), new Piloto.Resultado(16, 15, 0));
        resultadosAlbon.put(mapCarreras.get("30"), new Piloto.Resultado(18, 11, 0));
        Piloto p22 = new Piloto("22", "Alexander", "Albon", mapEq.get("9"), 29, "Tailandia", 0, 110, 12, resultadosAlbon);
        pilotos.add(p20);
        pilotos.add(p21);
        pilotos.add(p22);
        mapEq.get("9").getPilotos().add(p20);
        mapEq.get("9").getPilotos().add(p21);
        mapEq.get("9").getPilotos().add(p22);
        // Kick Sauber Ferrari
        Map<Carrera, Piloto.Resultado> resultadosBottas = new HashMap<>();
        resultadosBottas.put(mapCarreras.get("1"), new Piloto.Resultado(16, 19, 0));
        resultadosBottas.put(mapCarreras.get("2"), new Piloto.Resultado(16, 17, 0));
        resultadosBottas.put(mapCarreras.get("3"), new Piloto.Resultado(5, 14, 0));
        resultadosBottas.put(mapCarreras.get("4"), new Piloto.Resultado(13, 14, 0));
        resultadosBottas.put(mapCarreras.get("5"), new Piloto.Resultado(9, 12, 0));
        resultadosBottas.put(mapCarreras.get("6"), new Piloto.Resultado(10, 0, 0));
        resultadosBottas.put(mapCarreras.get("7"), new Piloto.Resultado(19, 19, 0));
        resultadosBottas.put(mapCarreras.get("8"), new Piloto.Resultado(16, 16, 0));
        resultadosBottas.put(mapCarreras.get("9"), new Piloto.Resultado(16, 18, 0));
        resultadosBottas.put(mapCarreras.get("10"), new Piloto.Resultado(17, 13, 0));
        resultadosBottas.put(mapCarreras.get("11"), new Piloto.Resultado(19, 13, 0));
        resultadosBottas.put(mapCarreras.get("12"), new Piloto.Resultado(12, 16, 0));
        resultadosBottas.put(mapCarreras.get("13"), new Piloto.Resultado(18, 18, 0));
        resultadosBottas.put(mapCarreras.get("14"), new Piloto.Resultado(18, 16, 0));
        resultadosBottas.put(mapCarreras.get("15"), new Piloto.Resultado(16, 15, 0));
        resultadosBottas.put(mapCarreras.get("16"), new Piloto.Resultado(12, 16, 0));
        resultadosBottas.put(mapCarreras.get("17"), new Piloto.Resultado(14, 15, 0));
        resultadosBottas.put(mapCarreras.get("18"), new Piloto.Resultado(16, 19, 0));
        resultadosBottas.put(mapCarreras.get("19"), new Piloto.Resultado(19, 16, 0));
        resultadosBottas.put(mapCarreras.get("20"), new Piloto.Resultado(16, 16, 0));
        resultadosBottas.put(mapCarreras.get("21"), new Piloto.Resultado(19, 16, 0));
        resultadosBottas.put(mapCarreras.get("22"), new Piloto.Resultado(19, 19, 0));
        resultadosBottas.put(mapCarreras.get("23"), new Piloto.Resultado(16, 17, 0));
        resultadosBottas.put(mapCarreras.get("24"), new Piloto.Resultado(15, 14, 0));
        resultadosBottas.put(mapCarreras.get("25"), new Piloto.Resultado(16, 16, 0));
        resultadosBottas.put(mapCarreras.get("26"), new Piloto.Resultado(11, 13, 0));
        resultadosBottas.put(mapCarreras.get("27"), new Piloto.Resultado(19, 18, 0));
        resultadosBottas.put(mapCarreras.get("28"), new Piloto.Resultado(13, 12, 0));
        resultadosBottas.put(mapCarreras.get("29"), new Piloto.Resultado(13, 11, 0));
        resultadosBottas.put(mapCarreras.get("30"), new Piloto.Resultado(9, 0, 0));
        Piloto p23 = new Piloto("23", "Valtteri", "Bottas", mapEq.get("10"), 35, "Finlandia", 0, 262, 0, resultadosBottas);
        Map<Carrera, Piloto.Resultado> resultadosZhou = new HashMap<>();
        resultadosZhou.put(mapCarreras.get("1"), new Piloto.Resultado(17, 11, 0));
        resultadosZhou.put(mapCarreras.get("2"), new Piloto.Resultado(20, 18, 0));
        resultadosZhou.put(mapCarreras.get("3"), new Piloto.Resultado(17, 15, 0));
        resultadosZhou.put(mapCarreras.get("4"), new Piloto.Resultado(20, 0, 0));
        resultadosZhou.put(mapCarreras.get("5"), new Piloto.Resultado(10, 9, 0));
        resultadosZhou.put(mapCarreras.get("6"), new Piloto.Resultado(16, 14, 0));
        resultadosZhou.put(mapCarreras.get("7"), new Piloto.Resultado(20, 20, 0));
        resultadosZhou.put(mapCarreras.get("8"), new Piloto.Resultado(19, 14, 0));
        resultadosZhou.put(mapCarreras.get("9"), new Piloto.Resultado(17, 15, 0));
        resultadosZhou.put(mapCarreras.get("10"), new Piloto.Resultado(18, 16, 0));
        resultadosZhou.put(mapCarreras.get("11"), new Piloto.Resultado(20, 15, 0));
        resultadosZhou.put(mapCarreras.get("12"), new Piloto.Resultado(15, 13, 0));
        resultadosZhou.put(mapCarreras.get("13"), new Piloto.Resultado(19, 20, 0));
        resultadosZhou.put(mapCarreras.get("14"), new Piloto.Resultado(20, 17, 0));
        resultadosZhou.put(mapCarreras.get("15"), new Piloto.Resultado(14, 18, 0));
        resultadosZhou.put(mapCarreras.get("16"), new Piloto.Resultado(18, 19, 0));
        resultadosZhou.put(mapCarreras.get("17"), new Piloto.Resultado(19, 0, 0));
        resultadosZhou.put(mapCarreras.get("18"), new Piloto.Resultado(17, 20, 0));
        resultadosZhou.put(mapCarreras.get("19"), new Piloto.Resultado(20, 18, 0));
        resultadosZhou.put(mapCarreras.get("20"), new Piloto.Resultado(17, 14, 0));
        resultadosZhou.put(mapCarreras.get("21"), new Piloto.Resultado(20, 15, 0));
        resultadosZhou.put(mapCarreras.get("22"), new Piloto.Resultado(20, 20, 0));
        resultadosZhou.put(mapCarreras.get("23"), new Piloto.Resultado(18, 19, 0));
        resultadosZhou.put(mapCarreras.get("24"), new Piloto.Resultado(19, 15, 0));
        resultadosZhou.put(mapCarreras.get("25"), new Piloto.Resultado(17, 17, 0));
        resultadosZhou.put(mapCarreras.get("26"), new Piloto.Resultado(19, 15, 0));
        resultadosZhou.put(mapCarreras.get("27"), new Piloto.Resultado(13, 13, 0));
        resultadosZhou.put(mapCarreras.get("28"), new Piloto.Resultado(20, 19, 0));
        resultadosZhou.put(mapCarreras.get("29"), new Piloto.Resultado(12, 8, 4));
        resultadosZhou.put(mapCarreras.get("30"), new Piloto.Resultado(15, 13, 0));
        Piloto p24 = new Piloto("24", "Guanyu", "Zhou", mapEq.get("10"), 25, "China", 0, 69, 4, resultadosZhou);
        pilotos.add(p23);
        pilotos.add(p24);
        mapEq.get("10").getPilotos().add(p23);
        mapEq.get("10").getPilotos().add(p24);

        return pilotos;
    }




}
