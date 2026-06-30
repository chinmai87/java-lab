// Class 1
class Student {
    String name;
    int age;

    // Default Constructor
    Student() {
        name = "Chinmai";
        age = 20;
    }

    void displayStudent() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}

// Class 2
class Teacher {
    String name;
    String subject;

    // Parameterized Constructor
    Teacher(String n, String s) {
        name = n;
        subject = s;
    }

    void displayTeacher() {
        System.out.println("Teacher Name: " + name);
        System.out.println("Subject: " + subject);
    }
}

// Class 3
class Course {
    String courseName;

    // Default Constructor
    Course() {
        courseName = "Object Oriented Programming";
    }

    void displayCourse() {
        System.out.println("Course Name: " + courseName);
    }
}

// Main Class
public class ClassObject {
    public static void main(String[] args) {

        // Object of Student class (Default Constructor)
        Student s1 = new Student();
        s1.displayStudent();

        System.out.println();

        // Object of Teacher class (Parameterized Constructor)
        Teacher t1 = new Teacher("Manisha", "Java");
        t1.displayTeacher();

        System.out.println();

        // Object of Course class (Default Constructor)
        Course c1 = new Course();
        c1.displayCourse();
    }
}