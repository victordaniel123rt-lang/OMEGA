package dgtic.core.ajedrez.service;

public class Emparejamiento {
    public Long id;
    public Long persona1;
    public Long persona2;

    public Emparejamiento(Long id, Long persona1, Long persona2) {
        this.id = id;
        this.persona1 = persona1;
        this.persona2 = persona2;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPersona1() {
        return persona1;
    }

    public void setPersona1(Long persona1) {
        this.persona1 = persona1;
    }

    public Long getPersona2() {
        return persona2;
    }

    public void setPersona2(Long persona2) {
        this.persona2 = persona2;
    }


    @Override
    public String toString() {
        return "Emparejamiento{" +
                "id=" + id +
                ", persona1=" + persona1 +
                ", persona2=" + persona2 +
                '}';
    }
}
