package day10;

public class FibbonacciSeries {
    public static int fib(int n){
        //base case
        if (n==0||n==1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
    public static void main(String[] args) {
        int terms=10;
        System.out.println("Fibonacci Series");
        for(int i=0;i<terms;i++){
            System.out.println(fib(i)+" ");
        }
    }
}
