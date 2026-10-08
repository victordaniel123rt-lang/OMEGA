package dgtic.core.INBRH26250522;

import java.util.Scanner;

public class INRH02FIBO {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a =0, b=1, c=0;
        int n = sc.nextInt();
        System.out.print(b + " ");
        for(int i =1; i<n; i++){
            c=b+a;
            System.out.print(c + " ");
            a=b;
            b=c;
        }
    }
}
