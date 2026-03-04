package DAY3;

import java.util.Scanner;

public class SQUARE {
    int Square(int n){
        return n*n;

    }
    public static void main(String[]args){
        SQUARE  ob=new SQUARE ();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(ob.Square(n));
    }
}

