/*
Create a Person class with variable: name and method walk().
Create Student class extending Person with method study().
Create Professor class extending Person with method teach().
Use 'this.name = name' inside constructor.
Create objects of Student and Professor and call inherited and own methods
*/
package DAY4;
class Person{
    String name;
    Person(String name){
        this.name=name;
    }
    void walk(){
        System.out.println(name+"is walking");
    }
}
class Student extends Person{
    Student(String name){
        super(name);
    }
    void study(){
        System.out.println(name+"is studying");
    }
}
class Professor extends Person{
    Professor(String name){
        super(name);
    }
    void teach(){
        System.out.println(name+"is teacher");
    }

}
public class CollegeLife {
    static void main(String[] args) {
        Student s=new Student("Nikhil");
        s.walk();
        s.study();

        Professor p=new Professor("GC");
        p.walk();
        p.teach();

    }
}
