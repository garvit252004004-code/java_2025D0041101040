package oops;

class Student {
    String name;
    int rollno;

    Student(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }

    void read() {
        System.out.println(name + " is Reading");
    }

    void write() {
        System.out.println(name + " is Writing");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Garvit", 101);

        s1.display();
        s1.read();
        s1.write();
    }
}
