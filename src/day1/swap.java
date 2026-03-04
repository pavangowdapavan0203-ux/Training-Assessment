package day1;

public class swap {
    static void main(String[] args)
    {
        int a=10,b=20;
        System.out.println("Before swapping"+a+" "+b);
        //1st->using temp
        /*int temp;
        temp=a;
        a=b;
        b=temp;
        System.out.println("After swapping"+a+" "+b);*/

        //2nd ->using arithmetic operator
       /* a=a+b;
        b=a-b;
        a=a+b;*/

      // System.out.println("Before swapping"+a+" "+b);*/

        //3rd ->bitwise operator
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("Before swapping"+a+" "+b);



    }
}
