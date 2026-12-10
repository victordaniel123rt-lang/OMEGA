package dgtic.core.INBRH301126_2;

import java.util.Scanner;

public class INRH07PALIN {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine().trim().replace(" ","").toLowerCase();
        char[] pal = new char[palabra.length()];
        for(int i =0; i<palabra.length(); i++){
            pal[i] = palabra.charAt((palabra.length()-1)-i);
        }
        String nueva = String.valueOf(pal).trim().toLowerCase();
        if (nueva.equals(palabra)){
            System.out.print("SI");
        }else {
            System.out.print("No");
        }

    }
}
