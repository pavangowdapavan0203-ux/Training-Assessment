package DAY4;
class Parent{
    void display(){
        System.out.println("Parent class");
    }
}
class Child extends Parent{
    void display1(){
        System.out.println("child class");
    }
}
public class SingleLevel {
    public static void main(String[] args) {
        Child c=new Child();
        c.display1();
        c.display();

        Parent p=new Parent();//parent class has access its own method
        p.display();
    }
}
