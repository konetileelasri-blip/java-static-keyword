class Student {

    static String college = "ABC College";

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
    }
}

public class StaticKeyword {
    public static void main(String[] args) {

        Student student1 = new Student("John", 20);
        Student student2 = new Student("Alice", 22);

        student1.displayDetails();

        System.out.println();

        student2.displayDetails();
    }
}
