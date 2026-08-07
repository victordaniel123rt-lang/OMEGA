package dgtic.core.biblioteca.model;

import java.util.List;

public class Usuario {

    private Long id;
    private String nombre;
    private List<Libro> librosPrestados;

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", librosPrestados=" + librosPrestados +
                '}';
    }

    public Usuario(Long id, List<Libro> librosPrestados, String nombre) {
        this.id = id;
        this.librosPrestados = librosPrestados;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Libro> getLibrosPrestados() {
        return librosPrestados;
    }

    public void setLibrosPrestados(List<Libro> librosPrestados) {
        this.librosPrestados = librosPrestados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
