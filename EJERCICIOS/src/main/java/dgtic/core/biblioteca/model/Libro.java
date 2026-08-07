package dgtic.core.biblioteca.model;

public class Libro {

    private Long id;
    private String titulo;
    private String autor;
    private Categoria categoria;
    private Boolean disponible;


    public Libro() {
    }

    public Libro(String autor, Categoria categoria, Boolean disponible, Long id, String titulo) {
        this.autor = autor;
        this.categoria = categoria;
        this.disponible = disponible;
        this.id = id;
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "autor='" + autor + '\'' +
                ", id=" + id +
                ", titulo='" + titulo + '\'' +
                ", categoria=" + categoria +
                ", disponible=" + disponible +
                '}';
    }
}
