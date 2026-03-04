package DAY4;
class Human{
    void eat(){
        System.out.println("humans eats pani puri");
    }
}
class shaktiman extends Human{
    void saveworld(){
        System.out.println("Saving the world");
    }
}
class Gangadhar extends Human{
    void earn(){
        System.out.println("gangadhar works as reporter");
    }
}
public class Hierarchial {
    static void main(String[] args) {
        shaktiman s=new shaktiman();
        s.eat();
        s.saveworld();

        Gangadhar g=new Gangadhar();
        g.eat();
        g.earn();
    }
}
