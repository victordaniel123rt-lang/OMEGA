package dgtic.core.ajedrez.main;

import dgtic.core.ajedrez.model.Jugador;
import dgtic.core.ajedrez.service.JugadorService;
import dgtic.core.ajedrez.service.TorneoService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        JugadorService serviceJugador = new JugadorService();
        TorneoService torneoService = new TorneoService();
        int opcion;
        do{
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Mostrar jugadores");
            System.out.println("3. Mostrar historial de un jugador");
            System.out.println("4. Crear Ronda");
            System.out.println("5. Registrar resultado de partida");
            System.out.println("0. salir");
            opcion = sc.nextInt();
            switch (opcion){
                case 1: serviceJugador.RegistrarJugador(); break;
                case 2: serviceJugador.mostrarJugadores(); break;
                case 3:
                    System.out.println("Introduce el id del jugador: ");
                    Long id = sc.nextLong();
                    serviceJugador.mostrarHistorialJugador(id);
                    break;
                case 4:
                    List<Jugador> jugadores = serviceJugador.obtenerJugadores();
                    torneoService.CrearRonda(jugadores); break;
                case 5:
                    System.out.println("Introduce el id de la partida");
                    Long i = sc.nextLong();
                    torneoService.registrarResultados(i); break;
            }
        }while (opcion!=0);
    }

}
