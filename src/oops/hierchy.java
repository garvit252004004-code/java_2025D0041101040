package oops;// ClassA: Grandparent
class ClassA {
    void methodA() {
        System.out.println("This is method from ClassA");
    }
}

// ClassB: Parent, inherits ClassA
class ClassB extends ClassA {
    void methodB() {
        System.out.println("This is method from ClassB");
    }
}

// ClassC: Child, inherits ClassB
class ClassC extends ClassB {
    void methodC() {
        System.out.println("This is method from ClassC");
    }
}

// Main class
public class MultilevelDemo {
    public static void main(String[] args) {
        ClassC obj = new ClassC();

        // Access methods from all classes
        obj.methodA();  // from ClassA
        obj.methodB();  // from ClassB
        obj.methodC();  // from ClassC
    }
}
