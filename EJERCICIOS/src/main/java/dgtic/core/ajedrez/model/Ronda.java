package dgtic.core.ajedrez.model;

import java.util.List;

public class Ronda {
    private int numero;
    private List<Partida> partidas;


    public Ronda(int numero, List<Partida> partidas) {
        this.numero = numero;
        this.partidas = partidas;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public List<Partida> getPartidas() {
        return partidas;
    }

    public void setPartidas(List<Partida> partidas) {
        this.partidas = partidas;
    }
}
