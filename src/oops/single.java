package oops;

class Parent{
    String name;
    int aadhar;
    String eyecolor="blue";

    void property(){
        System.out.println("Property of Parenr");
    }
    void Buisness() {
        System.out.println("Parent Buisness");
    }
}
class child extends Parent{
    String name;
    int aadhar;

    void Btech(){
        System.out.println("Child has Btech Degree");
    }
    void engineer(){
        System.out.println("Child ia an enginner");
    }
}



public class single {
    public static void main(String[] args){
        child obj=new child();
        System.out.println("Child Ki properties");
        System.out.println(obj.name);
        System.out.println(obj.aadhar);
        obj.Btech();
        obj.engineer();

        System.out.println("Parent Ki properties");
        System.out.println(obj.eyecolor);
        obj.property();
        obj.Buisness();

    }
}
