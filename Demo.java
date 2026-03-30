class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void walk() {
        System.out.println(name + " is walking.");
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }
}

class Student extends Person {
    protected String registrationNumber;
    protected int semester;

    public Student(String name, int age, String registrationNumber, int semester) {
        super(name, age);
        this.registrationNumber = registrationNumber;
        this.semester = semester;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Registration No: " + registrationNumber);
        System.out.println("Semester: " + semester);
    }

    @Override
    public String toString() {
        return "Student [registrationNumber=" + registrationNumber + ", semester=" + semester + "]";
    }
}

class GraduateStudent extends Student {
    private String researchTopic;
    private String supervisorName;

    public GraduateStudent(String name, int age, String registrationNumber, int semester, String researchTopic,
            String supervisorName) {
        super(name, age, registrationNumber, semester);
        this.researchTopic = researchTopic;
        this.supervisorName = supervisorName;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Research Topic: " + researchTopic);
        System.out.println("Supervisor: " + supervisorName);
    }

    @Override
    public String toString() {
        return "GraduateStudent [researchTopic=" + researchTopic + ", supervisorName=" + supervisorName + "]";
    }
}

public class Demo {
    public static void main(String[] args) {

        Person p = new Person("Sawera", 18);
        Student s = new Student("Sobia", 20, "FA25-BCS-153", 2);
        GraduateStudent g = new GraduateStudent("Sabahat", 19, "FA25-BCS-153", 7, "Data Sciences", "Dr. Sarmad");

        System.out.println("-----Person-----");
        p.display();
        System.out.println(p);
        p.walk();
        p.eat();

        System.out.println("\n-----Student-------");
        s.display();
        System.out.println(s);
        s.walk();
        s.eat();

        System.out.println("\n-----Graduate Student-------");
        g.display();
        System.out.println(g);
        g.walk();
        g.eat();
    }
}