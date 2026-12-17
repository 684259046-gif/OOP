public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;

        Student student2 = new Student();
        student2.name = "Alex";
        student2.score = 75;

        Student student3 = new Student();
        student3.name = "Babe";
        student3.score = 60;

        System.out.println(student1.name + ": " + student1.calculateGrade());
        System.out.println(student2.name + ": " + student2.calculateGrade());
        System.out.println(student3.name + ": " + student3.calculateGrade());
    }
}