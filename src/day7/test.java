package day7;

//Case 3: Object Created inside a method-locally defined
public class test {
    static void display(){
        test t1=new test();
        System.out.println(t1);
    }
    //System.out.println(t1);
    public static void main(String[] args) {
        test t=new test();
        System.out.println(t);
        t.display();
//Case 4: Anonmymous Object- donot have object reference
        new test();

    }

}
