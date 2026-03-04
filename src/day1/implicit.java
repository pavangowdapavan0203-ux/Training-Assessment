package day1;

public class implicit {
    static void main(String[] args) {
        int a=10;
        System.out.println(a);
        double d=a;//implicit(widening)
        System.out.println(d);
        int b=(int)d;//day1.implicit.explicit(narrowing)
        System.out.println(b);
    }

    public static class explicit
    {
        static void main(String[] args)
        {
            //int to byte
       /*     int a=127;
            System.out.println(a);
            byte b=(byte)a;
            System.out.println(b);*/



        }
    }
}
