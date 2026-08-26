package dgtic.core.ajedrez.model;

public class Partida {

    private Long id;
    private Long jugadorBlancas;
    private Long jugadorNegras;
    private Resultado resultado;
    private Integer ronda;

    public Partida() {
    }

    public Partida(Long id, Long jugadorBlancas, Long jugadorNegras, Resultado resultado, Integer ronda) {
        this.id = id;
        this.jugadorBlancas = jugadorBlancas;
        this.jugadorNegras = jugadorNegras;
        this.resultado = resultado;
        this.ronda = ronda;
    }

    @Override
    public String toString() {
        return "Partida{" +
                "id=" + id +
                ", jugadorBlancas=" + jugadorBlancas +
                ", jugadorNegras=" + jugadorNegras +
                ", resultado=" + resultado +
                ", ronda=" + ronda +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getJugadorBlancas() {
        return jugadorBlancas;
    }

    public void setJugadorBlancas(Long jugadorBlancas) {
        this.jugadorBlancas = jugadorBlancas;
    }

    public Long getJugadorNegras() {
        return jugadorNegras;
    }

    public void setJugadorNegras(Long jugadorNegras) {
        this.jugadorNegras = jugadorNegras;
    }

    public Resultado getResultado() {
        return resultado;
    }

    public void setResultado(Resultado resultado) {
        this.resultado = resultado;
    }

    public Integer getRonda() {
        return ronda;
    }

    public void setRonda(Integer ronda) {
        this.ronda = ronda;
    }
}
