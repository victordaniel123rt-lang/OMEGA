package dgtic.core.INBRH26250523;

import java.util.Scanner;

public class INRH04INVERT {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String palabra = sc.nextLine().trim();
        char[] nuevo = new char[palabra.length()];

        for(int i =0; i<palabra.length(); i++){
            nuevo[i] = palabra.charAt((palabra.length()-1)-i);
        }

        String rever =String.valueOf(nuevo);
        System.out.println(rever);
    }



}
