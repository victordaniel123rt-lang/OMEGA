package dgtic.core.pruebas;

import dgtic.core.ajedrez.service.Emparejamiento;

import java.util.ArrayList;
import java.util.List;

public class Pruebas {

    public static void main(String args[]){
        Long id = 0L;
        List<Emparejamiento> emparejamientos = new ArrayList<>();
        List<Persona> personas = new ArrayList<>(List.of(new Persona(1L, "Victor"),
                new Persona(2L, "Danel"),
                new Persona(3L, "Ana"),
                new Persona(4L, "Carmen")));

        //El objetivo de esta clase es simplemente hacer pruebas en emparejamientos
        for (int i = 0; i < personas.size() - 1; i += 2) {
            System.out.println(i);
            Persona persona1 = personas.get(i);
            Persona persona2 = personas.get(i + 1);

            id++;
            Emparejamiento emparejamiento = new Emparejamiento(
                    id,
                    persona1.getId(),
                    persona2.getId()
            );
            emparejamientos.add(emparejamiento);
        }


        for(Emparejamiento emp : emparejamientos){
            System.out.println(emp);
        }







    }

}
