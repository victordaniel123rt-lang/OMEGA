package dgtic.core.ajedrez.service;

import dgtic.core.ajedrez.model.Jugador;
import dgtic.core.ajedrez.model.Partida;
import dgtic.core.ajedrez.model.Resultado;
import dgtic.core.ajedrez.model.Ronda;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TorneoService {
    Scanner sc = new Scanner(System.in);
    JugadorService jugadorService = new JugadorService();
    Long id=0L;
    Integer numeroPartida =0;
    Integer numeroRonda =0;
    List<Partida> partidas = new ArrayList<>();
    List<Jugador> jugadores1 = new ArrayList<>();

    public void CrearRonda(List<Jugador> jugadores){
     partidas = generarEmparejamientos(jugadores);
     jugadores1 = jugadores;
    numeroRonda++;
    Ronda ronda = new Ronda(
                numeroRonda,partidas
        );
        System.out.println("=====RONDA CREADA CON EXITO=====");
        System.out.println("Ronda : " + ronda.getNumero());
        for (Partida p : partidas){

            System.out.println("Partida " + p.getId() + " --> " + p.getJugadorBlancas() + " vs " + p.getJugadorNegras());
        }

    }

    public List<Partida> generarEmparejamientos(List<Jugador> jugadores){
        List<Partida> partidas = new ArrayList<>();
            for (int i =0; i< jugadores.size()-1; i+=2){
                Jugador jugador = jugadores.get(i);
                Jugador jugador2 = jugadores.get(i+1);
                Long id1 = jugador.getId();
                Long id2 = jugador2.getId();
                id++;
                numeroPartida++;
                Partida partida  = new Partida(
                id, id1, id2, null,numeroPartida
                );
                partidas.add(partida);
            }
        return partidas;

    }


    public void registrarResultados(Long id){
        Jugador jugadorBlancas = new Jugador();
        Jugador jugadorNegras = new Jugador();
        System.out.println("Partidas actuales");
        System.out.println("JUGADOR BLANCAS======JUGADOR NEGRAS");
        for (Partida p : partidas){
            System.out.println("Partida " + p.getId() + " --> " + p.getJugadorBlancas() + " vs " + p.getJugadorNegras());
        }
        Partida p = new Partida();
        for (Partida partid : partidas){
            if(partid.getId().equals(id)){
                for(Jugador jugador : jugadores1){
                    if(jugador.getId().equals(partid.getJugadorBlancas()
                    )){jugadorBlancas=jugador;}
                }
                for(Jugador jugador : jugadores1){
                    if(jugador.getId().equals(partid.getJugadorNegras()
                    )){jugadorNegras=jugador;}
                }

                System.out.println("Partida seleccionada");
                System.out.println("Partida " + partid.getId() + " --> " + jugadorBlancas.getNombre() + " vs " + jugadorNegras.getNombre());
                p =partid;
            }
        }
        System.out.println("SELECCIONA LA OPCION QUE CORRESPONDE");
        System.out.println("1. BLANCAS_GANAN");
        System.out.println("2. NEGRAS_GANAN");
        System.out.println("3. EMPATE");
        int opcion = sc.nextInt();
        switch (opcion){
            case 1:
                System.out.println("Partida " + p.getId() + " --> " + p.getJugadorBlancas() + " vs " + p.getJugadorNegras() + " -> " + p.getJugadorBlancas()  + " GANA");
                p.setResultado(Resultado.BLANCAS_GANAN);
                break;
            case 2:
                System.out.println("Partida " + p.getId() + " --> " + p.getJugadorBlancas() + " vs " + p.getJugadorNegras() + " -> " +  p.getJugadorNegras()  + " GANA");
                p.setResultado(Resultado.NEGRAS_GANAN);
                break;
            case 3:
                System.out.println("Partida " + p.getId() + " --> " + p.getJugadorBlancas() + " vs " + p.getJugadorNegras() + " -> " + "EMPATE");
                p.setResultado(Resultado.EMPATE);
                break;
        }





    }











}
