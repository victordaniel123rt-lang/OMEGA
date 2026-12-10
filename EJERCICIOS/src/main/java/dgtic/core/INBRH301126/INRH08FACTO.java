package dgtic.core.INBRH301126;

import java.util.Scanner;

public class INRH08FACTO {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int total =1;
        for(int i =1; i<=n; i++){
            total = total*i;
        }
        System.out.print(total);
    }
}
