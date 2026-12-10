package dgtic.core.INBRH26250523;

import java.util.Scanner;

public class TablerodeAjedrez {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine().toLowerCase().trim().replaceAll(" ", "");
        char letra = palabra.charAt(0);
        int numero = Integer.parseInt(String.valueOf(palabra.charAt(1)));
        int x = letra-96;
        int y = x+numero;
        if(x>8 || numero>8){
            System.exit(0);
        }
        if(y%2==0){
            System.out.println("NEGRO");
        }else {
            System.out.println("BLANCO");
        }

    }


}
