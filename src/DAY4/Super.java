package DAY4;
class Apple
{
    String brand="Apple";
    Apple(){
        System.out.println("Apple COnstructor called");
    }
    void showBrand(){
        System.out.println("Brand:"+brand);
    }
}
class iphone extends Apple{
    String Brand="iphone 17";
    iphone(){
        super();// calling parent constructor
        System.out.println("iphone constructor called");
    }
    void display(){
        System.out.println("Model:"+Brand);
        System.out.println("Company"+super.brand);
        super.showBrand();//calling parents methods
    }
}
public class Super {
    static void main(String[] args) {
        iphone obj=new iphone();
        obj.display();

    }
}
