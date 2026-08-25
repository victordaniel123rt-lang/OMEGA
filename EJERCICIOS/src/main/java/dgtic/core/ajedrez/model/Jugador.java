package dgtic.core.ajedrez.model;

import java.util.List;

public class Jugador {
    private Long id;
    private String nombre;
    private Long elo;
    private Long puntos;
    private List<Partida> partidasJugadas;
    private Integer victorias;
    private Integer empates;
    private Integer derrotas;

    public Jugador() {
    }

    public Jugador(Integer derrotas, Long elo, Integer empates, Long id, String nombre, List<Partida> partidasJugadas, Long puntos, Integer victorias) {
        this.derrotas = derrotas;
        this.elo = elo;
        this.empates = empates;
        this.id = id;
        this.nombre = nombre;
        this.partidasJugadas = partidasJugadas;
        this.puntos = puntos;
        this.victorias = victorias;
    }

    public Integer getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(Integer derrotas) {
        this.derrotas = derrotas;
    }

    public Long getElo() {
        return elo;
    }

    public void setElo(Long elo) {
        this.elo = elo;
    }

    public Integer getEmpates() {
        return empates;
    }

    public void setEmpates(Integer empates) {
        this.empates = empates;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Partida> getPartidasJugadas() {
        return partidasJugadas;
    }

    public void setPartidasJugadas(List<Partida> partidasJugadas) {
        this.partidasJugadas = partidasJugadas;
    }

    public Long getPuntos() {
        return puntos;
    }

    public void setPuntos(Long puntos) {
        this.puntos = puntos;
    }

    public Integer getVictorias() {
        return victorias;
    }

    public void setVictorias(Integer victorias) {
        this.victorias = victorias;
    }

    @Override
    public String toString() {
        return "Jugador : " +
                "id: " + id +
                "nombre : " + nombre +
                "elo=" + elo +
                "puntos=" + puntos +
                "partidasJugadas=" + partidasJugadas +
                "victorias=" + victorias +
                "derrotas=" + derrotas +
                "empates=" + empates;
    }
}
