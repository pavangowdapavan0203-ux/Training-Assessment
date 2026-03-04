package day2;
import java.util.Scanner;
public class reverse {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int rev=0;
        while(n>0)
        {
            int d=n%10;
            rev=rev*10+d;
            n=n/10;
        }
        System.out.println("reverse"+rev);
    }
}
