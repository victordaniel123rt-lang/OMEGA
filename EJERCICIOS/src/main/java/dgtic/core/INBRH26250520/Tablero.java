package dgtic.core.INBRH26250520;

import java.util.Scanner;

public class Tablero {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine().toLowerCase().replaceAll("\\s+", "").trim();
        char letra = palabra.charAt(0);
        int num = Integer.parseInt(String.valueOf(palabra.charAt(1)));
        int resultado = (letra-96) + num;
        if(resultado>16) {System.exit(0);}
        else if (resultado%2==0) {
            System.out.println("NEGRO");

        } else {
            System.out.println("BLANCO");
        }

    }
}
