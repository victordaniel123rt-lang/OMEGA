package dgtic.core.INBRH26250520;

import java.util.Scanner;

public class INRH01ATM {
    public static void main(String args[]){
        double aguinaldo = 13000;
        Scanner sc = new Scanner(System.in);
        double monto = 0;
        int t = sc.nextInt();
        if(t<0 || t==0){System.exit(0);}
        for(int i = 1; i<= t; i++){
            double m = sc.nextDouble();
            monto = monto + m;
        }
        if (monto>aguinaldo || monto <0){System.exit(0);}
        aguinaldo = aguinaldo-monto;
        System.out.println(aguinaldo);

    }
}
