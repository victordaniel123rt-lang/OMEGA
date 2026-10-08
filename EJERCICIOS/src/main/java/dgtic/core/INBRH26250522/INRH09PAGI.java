package dgtic.core.INBRH26250522;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.util.stream.Collectors.joining;

public class INRH09PAGI {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int r =sc.nextInt(); int p = sc.nextInt();
        int fin =r*p;
        int inicio = fin-r;
        List<Integer> numeros = new ArrayList<>();
         for(int i =1; i<=n; i++){
             numeros.add(i);
         }
         if(inicio>=n){
             System.out.print("INVALIDA");
         }
         String pagina = numeros.stream().filter(j->j>inicio).filter(k->k<=fin).map(String::valueOf).collect(joining(","));
         System.out.print(pagina);
    }
}
