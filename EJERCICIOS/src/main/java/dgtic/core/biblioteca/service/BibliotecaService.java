package dgtic.core.biblioteca.service;

import dgtic.core.biblioteca.model.Libro;

import java.util.List;

public interface BibliotecaService {

    void obtenerTodos();
    void prestarLibro(Long usuario, Long libro);
    void disponibles();
    void librosPorUsuario(Long usuario);
    void devolverLibro(Long usuario, Long libro);

}
