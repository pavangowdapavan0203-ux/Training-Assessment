package day1;

import java.util.Scanner;

public class greaterof2 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the 1st no");
        int a=sc.nextInt();
        System.out.println("enter the 2nd no");
        int b= sc.nextInt();
        System.out.println("enter the 3rd no");
        int c= sc.nextInt();
        if(a > b) {
            System.out.println(a + "is greater");
        }
        else if (b>c) {
                System.out.println(b + "is greater");
            }
                else {
                System.out.println(c + "is greater");


        }


    }
}
