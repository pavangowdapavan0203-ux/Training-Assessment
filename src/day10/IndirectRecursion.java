package day10;

public class IndirectRecursion {
    static void odd(int n,int limit){
        //base case-> to stop the condition
        if(n>limit)return;
        System.out.println((n+1)+" ");
        even(n+1,limit);
    }
    static void even(int n,int limit){
        //base case-> to stop the condition
        if(n>limit)return;
        System.out.println((n-1)+" ");
        odd(n-1,limit);
    }
    public static void main(String[] args) {
        int limit=10;
        odd(1,limit);
    }
}
