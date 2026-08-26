package dgtic.core.INBRH26250521;

import java.util.Arrays;
import java.util.Scanner;


public class INRH07PALIN {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine().trim();
        char[] uno = new char[palabra.length()];
        for(int i =0; i<palabra.length(); i++){
            uno[i]=palabra.charAt(palabra.length()-i-1);
        }
        String reverse = new String(uno);
        System.out.println(reverse);
    }

}
