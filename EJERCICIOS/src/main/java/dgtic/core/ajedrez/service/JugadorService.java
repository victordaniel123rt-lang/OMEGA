package dgtic.core.ajedrez.service;

import dgtic.core.ajedrez.model.Jugador;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JugadorService {

    List<Long> ids = new ArrayList<>();
    List<Jugador> jugadores = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    boolean existe=false;


    public void RegistrarJugador(){

        do{
            System.out.println("==========REGISTRO DE JUGADORES============");
            System.out.println("Introduce el id (id>0): ");
            Long id = sc.nextLong();
            sc.nextLine();
            existe = existeId(id);
            System.out.println("Introduce el nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Introduce el ELO del jugador: ");
            Long elo = sc.nextLong();
            Jugador jugador = new Jugador();
            jugador.setNombre(nombre);
            jugador.setElo(elo);
            jugador.setId(id);
            jugador.setPartidasJugadas(new ArrayList<>());
            jugador.setVictorias(0);
            jugador.setDerrotas(0);
            jugador.setEmpates(0);
            jugador.setPuntos(0L);
            if (existe){
                System.out.println("El id que intentas registrar ya existe, elige uno diferente");
            }else{
                System.out.println("¡Jugador creado con éxito!");
                System.out.println(jugador.getId() + ".  " + jugador.getNombre() + " " + jugador.getPuntos() + " pts  |   ELO " + jugador.getElo() + " | V: " + jugador.getVictorias() + " E: " + jugador.getEmpates() + " D: " + jugador.getDerrotas());
                jugadores.add(jugador);
                ids.add(id);
            }
        }while (existe);

    }


    public void mostrarJugadores(){
        for(Jugador jugador : jugadores){
            System.out.println(jugador.getId() + ".  " + jugador.getNombre() + " " + jugador.getPuntos() + " pts  |   ELO " + jugador.getElo() + " | V: " + jugador.getVictorias() + " E: " + jugador.getEmpates() + " D: " + jugador.getDerrotas() );
        }
    }

    public void mostrarHistorialJugador(Long id){
        for(Jugador jugador : jugadores){
            Long i = jugador.getId();
            if(i.equals(id)){
                System.out.println(jugador.getId() + ".  " + jugador.getNombre() + " " + jugador.getPuntos() + " pts  |   ELO " + jugador.getElo() + " | V: " + jugador.getVictorias() + " E: " + jugador.getEmpates() + " D: " + jugador.getDerrotas() );
                break;
            }else{
                System.out.println("El id ingresado no corresponde a ningún jugador");
            }
        }
    }


    public boolean existeId(Long id){
        for(Long p : ids){
            if(p.equals(id)) existe=true;
            else {existe=false; }
        }
        return existe;
    }

    public List<Jugador> obtenerJugadores(){
        return jugadores;
    }





}
