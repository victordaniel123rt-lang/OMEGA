package dgtic.core.biblioteca.service;

import dgtic.core.biblioteca.model.Libro;
import dgtic.core.biblioteca.model.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static dgtic.core.biblioteca.model.Categoria.*;

public class BibliotecaServiceImpl implements BibliotecaService{
    List<Libro> libros = List.of(
            new Libro("Robert C. Martin", PROGRAMACION, true, 1L,"Clean Code"),
            new Libro("J.R.R. Tolkien",FANTASIA, true,2L,"El Hobbit"),
            new Libro("Joshua Bloch",PROGRAMACION,true,3L,"Java Efectivo"),
            new Libro("Frank Herbert",CIENCIA_FICCION, true, 4L, "Dune"),
            new Libro(" Gabriel García Márquez", NOVELA,true, 5L, "Cien años de soledad")
    );

    List<Usuario> usuarios = List.of(
            new Usuario(1L,new ArrayList<>(),"Victor"),
            new Usuario(2L, new ArrayList<>(), "Daniel"),
            new Usuario(3L, new ArrayList<>(),"Luis")
    );


    @Override
    public void obtenerTodos() {
        for(Libro libro : libros){
            System.out.println(libro);
        }
    }

    @Override
    public void prestarLibro(Long usuario, Long libro) {
        Optional<Usuario> optional = usuarios.stream().filter(u->u.getId().equals(usuario)).findFirst();
        Optional<Libro> optionalLibro = libros.stream().filter(l->l.getId().equals(libro)).findFirst();
        if(!optionalLibro.isPresent()){
            System.out.println("El libro solicitado no existe");
            return;
        }
        if(!optional.isPresent()){
            System.out.println("El usuario no existe");
            return;
        }
        Libro lib = optionalLibro.get();
        if(lib.getDisponible().equals(false)){
            System.out.println("El libro no esta disponible");
            return;
        }
        Usuario user = optional.get();
        List<Libro> prestados = user.getLibrosPrestados();
        if(prestados.size()>3){
            System.out.println("El usuario cuenta con mas de 3 libros prestados");
            return;
        }

        lib.setDisponible(false);
        prestados.add(lib);

        System.out.println("Préstamo realizado correctamente.");
    }

    @Override
    public void disponibles() {
       List<Libro> disponibles = libros.stream().filter(l->l.getDisponible().equals(true)).toList();
       for(Libro libro : disponibles){
           System.out.println(libro);
       }
    }

    @Override
    public void librosPorUsuario(Long usuario) {
        Optional<Usuario> optional = usuarios.stream().filter(u->u.getId().equals(usuario)).findFirst();
        if(!optional.isPresent()){
            System.out.println("El usuario no existe.");
        }
        Usuario user = optional.get();
        List<Libro> porUsuario= user.getLibrosPrestados();
        for(Libro libro : porUsuario){
            System.out.println(libro);
        }
    }

    @Override
    public void devolverLibro(Long usuario, Long libro) {
        Optional<Usuario> optional = usuarios.stream().filter(u->u.getId().equals(usuario)).findFirst();
        Optional<Libro> optionalLibro = libros.stream().filter(l->l.getId().equals(libro)).findFirst();
        if(!optionalLibro.isPresent()){
            System.out.println("El libro solicitado no existe");
            return;
        }
        if(!optional.isPresent()){
            System.out.println("El usuario no existe");
            return;
        }
        Libro lib = optionalLibro.get();
        Usuario user = optional.get();
        lib.setDisponible(true);
        List<Libro> libros = user.getLibrosPrestados();
        libros.remove(lib);
        System.out.println("Libro devuelto correctamente.");
    }
}
