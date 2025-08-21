package edu.co.compensar.f1.gestion;

import edu.co.compensar.f1.gestion.servicio.*;
import edu.co.compensar.f1.gestion.modelo.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        CargaDatos loader = new CargaDatos();
        Servicios service = new Servicios(loader);
        Scanner scanner = new Scanner(System.in);

        int opcion;
        do {
            System.out.println("\n=== MENÚ FÓRMULA 1 ===");
            System.out.println("1. Información de un equipo");
            System.out.println("2. Información de un piloto");
            System.out.println("3. Información de un circuito");
            System.out.println("4. Puntos acumulados de pilotos hasta un GP");
            System.out.println("5. Tabla de posiciones por llegada en un GP");
            System.out.println("6. Posiciones de constructores en un GP");
            System.out.println("7. Clasificación final de pilotos 2024");
            System.out.println("8. Clasificación final de constructores 2024");
            System.out.println("9. Comparar 2 equipos");
            System.out.println("10. Comparar 2 pilotos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el ID del equipo:\n"
                            + "1. McLaren Mercedes\n"
                            + "2. Ferrari\n"
                            + "3. Red Bull Racing Honda RBPT\n"
                            + "4. Mercedes\n"
                            + "5. Aston Martin Aramco Mercedes\n"
                            + "6. Alpine Renault\n"
                            + "7. Haas Ferrari\n"
                            + "8. RB Honda RBPT\n"
                            + "9. Williams Mercedes\n"
                            + "10. Kick Sauber Ferrari\n"
                    );
                    String idEquipo = scanner.nextLine();
                    service.buscarEquipo(idEquipo);
                    break;
                case 2:
                    System.out.print(
                            "Ingrese el ID del piloto:\n" +
                                    "1.\tMax Verstappen\n" +
                                    "2.\tSergio Pérez\n" +
                                    "3.\tLando Norris\n" +
                                    "4.\tOscar Piastri\n" +
                                    "5.\tCharles Leclerc\n" +
                                    "6.\tCarlos Sainz\n" +
                                    "7.\tGeorge Russell\n" +
                                    "8.\tLewis Hamilton\n" +
                                    "9.\tFernando Alonso\n" +
                                    "10.\tLance Stroll\n" +
                                    "11.\tEsteban Ocon\n" +
                                    "12.\tPierre Gasly\n" +
                                    "13.\tJack Doohan\n" +
                                    "14.\tOliver Bearman\n" +
                                    "15.\tKevin Magnussen\n" +
                                    "16.\tNico Hülkenberg\n" +
                                    "17.\tYuki Tsunoda\n" +
                                    "18.\tDaniel Ricciardo\n" +
                                    "19.\tLiam Lawson\n" +
                                    "20.\tFranco Colapinto\n" +
                                    "21.\tLogan Sargeant\n" +
                                    "22.\tAlexander Albon\n" +
                                    "23.\tValtteri Bottas\n" +
                                    "24.\tGuanyu Zhou\n"
                    );
                    String idPiloto = scanner.nextLine();
                    service.buscarPiloto(idPiloto);
                    break;
                case 3:
                    System.out.print(
                            "Ingrese el ID del circuito:\n" +
                                    "1.\tCircuito Internacional de Baréin\n" +
                                    "2.\tCircuito de la Calle de Yeda\n" +
                                    "3.\tAlbert Park\n" +
                                    "4.\tSuzuka\n" +
                                    "5.\tCircuito Internacional de Shanghái\n" +
                                    "6.\tMiami International Autodrome\n" +
                                    "7.\tImola (Autodromo Enzo e Dino Ferrari)\n" +
                                    "8.\tCircuito de Mónaco\n" +
                                    "9.\tCircuito Gilles Villeneuve\n" +
                                    "10.\tCircuito de Barcelona-Catalunya\n" +
                                    "11.\tRed Bull Ring\n" +
                                    "12.\tSilverstone\n" +
                                    "13.\tHungaroring\n" +
                                    "14.\tSpa-Francorchamps\n" +
                                    "15.\tCircuito de Zandvoort\n" +
                                    "16.\tMonza\n" +
                                    "17.\tBakú (Circuito Urbano)\n" +
                                    "18.\tMarina Bay\n" +
                                    "19.\tCircuito de las Américas\n" +
                                    "20.\tAutódromo Hermanos Rodríguez\n" +
                                    "21.\tInterlagos\n" +
                                    "22.\tLas Vegas Street Circuit\n" +
                                    "23.\tCircuito Internacional de Losail\n" +
                                    "24.\tYas Marina\n" );
                    String idCircuito = scanner.nextLine();
                    service.buscarCircuito(idCircuito);
                    break;
                case 4:
                    System.out.print("Ingrese el ID del GP:\n" +
                            "1.  Bahrain\n" +
                            "2.  Saudi Arabia\n" +
                            "3.  Australia\n" +
                            "4.  Japan\n" +
                            "5.  China Sprint\n" +
                            "6.  China\n" +
                            "7.  Miami Sprint\n" +
                            "8.  Miami\n" +
                            "9.  Emilia-Romagna\n" +
                            "10. Monaco\n" +
                            "11. Canada\n" +
                            "12. Spain\n" +
                            "13. Austria Sprint\n" +
                            "14. Austria\n" +
                            "15. Great Britain\n" +
                            "16. Hungary\n" +
                            "17. Belgium\n" +
                            "18. Netherlands\n" +
                            "19. Italy\n" +
                            "20. Azerbaijan\n" +
                            "21. Singapore\n" +
                            "22. United States Sprint\n" +
                            "23. United States\n" +
                            "24. Mexico\n" +
                            "25. Brazil Sprint\n" +
                            "26. Brazil\n" +
                            "27. Las Vegas\n" +
                            "28. Qatar Sprint\n" +
                            "29. Qatar\n" +
                            "30. Abu Dhabi\n");
                    String idCarreraPts = scanner.nextLine();
                    Map<Piloto, Integer> puntos = service.puntosPilotosAcumuladosHastaCarrera(idCarreraPts);
                    puntos.forEach((p, pts) -> System.out.println(p.getNombre() + " " + p.getApellido() + ": " + pts + " pts"));
                    break;
                case 5:
                    System.out.print("Ingrese el ID del GP:\n" +
                            "1.  Bahrain\n" +
                            "2.  Saudi Arabia\n" +
                            "3.  Australia\n" +
                            "4.  Japan\n" +
                            "5.  China Sprint\n" +
                            "6.  China\n" +
                            "7.  Miami Sprint\n" +
                            "8.  Miami\n" +
                            "9.  Emilia-Romagna\n" +
                            "10. Monaco\n" +
                            "11. Canada\n" +
                            "12. Spain\n" +
                            "13. Austria Sprint\n" +
                            "14. Austria\n" +
                            "15. Great Britain\n" +
                            "16. Hungary\n" +
                            "17. Belgium\n" +
                            "18. Netherlands\n" +
                            "19. Italy\n" +
                            "20. Azerbaijan\n" +
                            "21. Singapore\n" +
                            "22. United States Sprint\n" +
                            "23. United States\n" +
                            "24. Mexico\n" +
                            "25. Brazil Sprint\n" +
                            "26. Brazil\n" +
                            "27. Las Vegas\n" +
                            "28. Qatar Sprint\n" +
                            "29. Qatar\n" +
                            "30. Abu Dhabi\n");
                    String idGP = scanner.nextLine();
                    List<Piloto> posiciones = service.obtenerTablaPosicionesPorLlegada(idGP);
                    posiciones.forEach(p -> {
                        Piloto.Resultado r = p.getResultados().get(service.buscarCarrera(idGP));
                        System.out.println(r.getPosicionLlegada() + ". " + p.getNombre() + " " + p.getApellido() + " - " + r.getPuntos() + " pts");
                    });
                    break;
                case 6:
                    System.out.print("Ingrese el ID del GP:\n" +
                            "1.  Bahrain\n" +
                            "2.  Saudi Arabia\n" +
                            "3.  Australia\n" +
                            "4.  Japan\n" +
                            "5.  China Sprint\n" +
                            "6.  China\n" +
                            "7.  Miami Sprint\n" +
                            "8.  Miami\n" +
                            "9.  Emilia-Romagna\n" +
                            "10. Monaco\n" +
                            "11. Canada\n" +
                            "12. Spain\n" +
                            "13. Austria Sprint\n" +
                            "14. Austria\n" +
                            "15. Great Britain\n" +
                            "16. Hungary\n" +
                            "17. Belgium\n" +
                            "18. Netherlands\n" +
                            "19. Italy\n" +
                            "20. Azerbaijan\n" +
                            "21. Singapore\n" +
                            "22. United States Sprint\n" +
                            "23. United States\n" +
                            "24. Mexico\n" +
                            "25. Brazil Sprint\n" +
                            "26. Brazil\n" +
                            "27. Las Vegas\n" +
                            "28. Qatar Sprint\n" +
                            "29. Qatar\n" +
                            "30. Abu Dhabi\n");
                    String idConst = scanner.nextLine();
                    List<Equipo> equipos = service.posicionesEscuderiasEnCarrera(idConst);
                    break;
                case 7:
                    Map<Piloto, Integer> finalPilotos = service.puntosPilotosAcumuladosHastaCarrera("30");
                    int pos = 1;
                    //Usamos entrySet ya que queremos acceder a la clave y al valor del mapa, devuelve asi <k,v>
                    for (Map.Entry<Piloto, Integer> entry : finalPilotos.entrySet()) {
                        Piloto p = entry.getKey();
                        System.out.printf("%d. %s %s - %d pts%n", pos++, p.getNombre(), p.getApellido(), entry.getValue());
                    }
                    break;
                case 8:
                    Map<Equipo, Integer> finalConst = service.puntosConstructoresAcumuladosHastaCarrera("30");
                    int posEq = 1;
                    for (Map.Entry<Equipo, Integer> e : finalConst.entrySet()) {
                        System.out.printf("%d. %s – %d pts%n", posEq++, e.getKey().getNombre(), e.getValue());
                    }
                    break;
                case 9:
                    System.out.print("Ingrese el ID del equipo 1:\n"
                                    + "1. McLaren Mercedes\n"
                                    + "2. Ferrari\n"
                                    + "3. Red Bull Racing Honda RBPT\n"
                                    + "4. Mercedes\n"
                                    + "5. Aston Martin Aramco Mercedes\n"
                                    + "6. Alpine Renault\n"
                                    + "7. Haas Ferrari\n"
                                    + "8. RB Honda RBPT\n"
                                    + "9. Williams Mercedes\n"
                                    + "10. Kick Sauber Ferrari\n");
                    String idEquipo1 = scanner.nextLine();
                    System.out.print("Ingrese el ID del equipo 2:\n"
                            + "1. McLaren Mercedes\n"
                            + "2. Ferrari\n"
                            + "3. Red Bull Racing Honda RBPT\n"
                            + "4. Mercedes\n"
                            + "5. Aston Martin Aramco Mercedes\n"
                            + "6. Alpine Renault\n"
                            + "7. Haas Ferrari\n"
                            + "8. RB Honda RBPT\n"
                            + "9. Williams Mercedes\n"
                            + "10. Kick Sauber Ferrari\n");
                    String idEquipo2 = scanner.nextLine();
                    System.out.println(service.compararEquipos(idEquipo1, idEquipo2));
                    break;
                case 10:
                    System.out.print(
                            "Ingrese el ID del piloto 1:\n" +
                                    "1.\tMax Verstappen\n" +
                                    "2.\tSergio Pérez\n" +
                                    "3.\tLando Norris\n" +
                                    "4.\tOscar Piastri\n" +
                                    "5.\tCharles Leclerc\n" +
                                    "6.\tCarlos Sainz\n" +
                                    "7.\tGeorge Russell\n" +
                                    "8.\tLewis Hamilton\n" +
                                    "9.\tFernando Alonso\n" +
                                    "10.\tLance Stroll\n" +
                                    "11.\tEsteban Ocon\n" +
                                    "12.\tPierre Gasly\n" +
                                    "13.\tJack Doohan\n" +
                                    "14.\tOliver Bearman\n" +
                                    "15.\tKevin Magnussen\n" +
                                    "16.\tNico Hülkenberg\n" +
                                    "17.\tYuki Tsunoda\n" +
                                    "18.\tDaniel Ricciardo\n" +
                                    "19.\tLiam Lawson\n" +
                                    "20.\tFranco Colapinto\n" +
                                    "21.\tLogan Sargeant\n" +
                                    "22.\tAlexander Albon\n" +
                                    "23.\tValtteri Bottas\n" +
                                    "24.\tGuanyu Zhou\n"
                    );
                    String idPiloto1 = scanner.nextLine();
                    System.out.print(
                            "Ingrese el ID del piloto 2:\n" +
                                    "1.\tMax Verstappen\n" +
                                    "2.\tSergio Pérez\n" +
                                    "3.\tLando Norris\n" +
                                    "4.\tOscar Piastri\n" +
                                    "5.\tCharles Leclerc\n" +
                                    "6.\tCarlos Sainz\n" +
                                    "7.\tGeorge Russell\n" +
                                    "8.\tLewis Hamilton\n" +
                                    "9.\tFernando Alonso\n" +
                                    "10.\tLance Stroll\n" +
                                    "11.\tEsteban Ocon\n" +
                                    "12.\tPierre Gasly\n" +
                                    "13.\tJack Doohan\n" +
                                    "14.\tOliver Bearman\n" +
                                    "15.\tKevin Magnussen\n" +
                                    "16.\tNico Hülkenberg\n" +
                                    "17.\tYuki Tsunoda\n" +
                                    "18.\tDaniel Ricciardo\n" +
                                    "19.\tLiam Lawson\n" +
                                    "20.\tFranco Colapinto\n" +
                                    "21.\tLogan Sargeant\n" +
                                    "22.\tAlexander Albon\n" +
                                    "23.\tValtteri Bottas\n" +
                                    "24.\tGuanyu Zhou\n"
                    );
                    String idPilotoo2 = scanner.nextLine();
                    System.out.println(service.compararPilotos(idPiloto1, idPilotoo2));
                    break;
                case 0:
                    System.out.println("¡Gracias por usar el sistema de gestión F1!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while(opcion != 0);

        scanner.close();
    }
}
