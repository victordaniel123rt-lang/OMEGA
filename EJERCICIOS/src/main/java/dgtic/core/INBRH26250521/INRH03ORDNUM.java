package dgtic.core.INBRH26250521;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import static java.util.stream.Collectors.joining;

public class INRH03ORDNUM {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String cadena = sc.nextLine().toLowerCase().replaceAll("\\s+", "").trim();
        String[] nums = cadena.split(",");
        List<Integer> numeros = new ArrayList<>();
     for(int i =0; i<nums.length; i++){
            int numero = Integer.parseInt(String.valueOf(nums[i]));
            numeros.add(numero);
        }
     String cadenaNueva = numeros.stream().sorted(Comparator.reverseOrder()).map(String::valueOf).collect(joining(","));
     System.out.println(cadenaNueva);

    }
}
