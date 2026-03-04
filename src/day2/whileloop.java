package day2;

import java.util.Scanner;

public class whileloop {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int i=1;
        while(i<=n) {
            System.out.println(i + " ");
            i += 2;
        }

    }
}
