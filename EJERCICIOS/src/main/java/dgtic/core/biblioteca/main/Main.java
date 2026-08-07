package dgtic.core.biblioteca.main;

import dgtic.core.biblioteca.service.BibliotecaService;
import dgtic.core.biblioteca.service.BibliotecaServiceImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        BibliotecaService service = new BibliotecaServiceImpl();
        Scanner sc = new Scanner(System.in);
        int opcion;
        long idUser;
        long idLibro;
        do{
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Mostrar Libros");
            System.out.println("2. Prestar un libro");
            System.out.println("3. Devolver un libro");
            System.out.println("4. Mostrar libros disponibles");
            System.out.println("5. Mostrar los libros de un usuario");
            System.out.println("6. Salir");
            opcion=sc.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("===========LIBROS===========");
                    service.obtenerTodos();
                    break;
                case 2:
                    System.out.println("Ingresa el ID del usuario");
                    idUser = sc.nextLong();
                    System.out.println("Ingresa el ID del libro");
                    idLibro = sc.nextLong();
                    service.prestarLibro(idUser,idLibro);
                    break;
                case 3:
                    System.out.println("Ingresa el ID del usuario");
                    idUser = sc.nextLong();
                    System.out.println("Ingresa el ID del libro");
                    idLibro = sc.nextLong();
                    service.devolverLibro(idUser,idLibro);
                    break;
                case 4:
                    System.out.println("===========LIBROS DISPONIBLES===========");
                    service.disponibles();
                    break;
                case 5:
                    System.out.println("Ingresa el ID del usuario");
                    idUser = sc.nextLong();
                    service.librosPorUsuario(idUser);
                    break;
            }
        }while (opcion!=6);
    }
}
