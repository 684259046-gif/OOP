public class StudentDemo {
    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;

        Student student = new Student();
        student.name = "Alex";
        student.score = 75;

        Student student = new Student();
        student.name = "Babe";
        student.score = 65;

        student.displayInfo();
    }
}