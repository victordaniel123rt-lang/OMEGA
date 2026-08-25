package dgtic.core.ajedrez.service;

import dgtic.core.ajedrez.model.Jugador;
import dgtic.core.ajedrez.model.Partida;
import dgtic.core.ajedrez.model.Ronda;

import java.util.ArrayList;
import java.util.List;

public class TorneoService {

    JugadorService jugadorService = new JugadorService();
    Long id=0L;
    Integer numeroPartida =0;
    Integer numeroRonda =0;

    public void CrearRonda(List<Jugador> jugadores){
        System.out.println(jugadores.size());
    List<Partida> partidas = generarEmparejamientos(jugadores);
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
        while(!jugadores.isEmpty()){
            if (jugadores.size()==1){break;}
            int j=1;
            for (int i =0; i< jugadores.size(); i++){
                Jugador jugador = jugadores.get(i);
                Jugador jugador2 = jugadores.get(j);
                Long id1 = jugador.getId();
                Long id2 = jugador2.getId();
                id++;
                numeroPartida++;
                Partida partida  = new Partida(
                id, id1, id2, null,numeroPartida
                );
                partidas.add(partida);
                jugadores.remove(jugador2);
                jugadores.remove(jugador);
                j++;
            }


        }
        return partidas;

    }





}
