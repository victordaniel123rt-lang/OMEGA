package dgtic.core.INBRH301126_2;

import java.util.Scanner;

public class INRH04INVERT {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine().trim();
        char[] nueva = new char[palabra.length()];
        for(int i = 0; i<palabra.length(); i++){
            nueva[i]=palabra.charAt((palabra.length()-1)-i);
        }
        String rever = String.valueOf(nueva);
        System.out.println(rever);
    }


}
