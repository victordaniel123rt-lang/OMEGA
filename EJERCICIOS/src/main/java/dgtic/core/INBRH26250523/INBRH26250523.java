package dgtic.core.INBRH26250523;

import java.util.*;

import static java.util.stream.Collectors.joining;

public class INBRH26250523 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String palabra = sc.nextLine();
        String[] arreglo = palabra.split(",");
        List<Integer> numeros = new ArrayList<>();
        for(int i =0; i<arreglo.length; i++){
            numeros.add(Integer.parseInt(arreglo[i]));
        }

        String finale = numeros.stream().sorted(Comparator.reverseOrder()).map(Objects::toString).collect(joining(","));
        System.out.println(finale);


    }
}
