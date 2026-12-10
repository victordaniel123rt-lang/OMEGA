package dgtic.core.INBRH301126_2;

import java.util.Scanner;

public class Chicharronera {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double a =sc.nextDouble();
        double b =sc.nextDouble();
        double c =sc.nextDouble();
        if(a==0){
            System.exit(0);
        }
        double disc = (b*b)-4*(a*c);
        if(disc<0){
            System.exit(0);
        }
        double raiz = Math.sqrt(disc);
        double x1 = (-(b)+raiz)/2*a;
        double x2 = (-(b)-raiz)/2*a;

        System.out.print((int)x1 + " " + (int)x2);

    }
}
