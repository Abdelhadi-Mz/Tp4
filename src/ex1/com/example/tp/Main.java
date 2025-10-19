package ex1.com.example.tp;



public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Alice", "Dupont");
        Student student2 = new Student("Bob", "Martin");

        student1.addGrade(14.5);
        student1.addGrade(12.0);
        student1.addGrade(16.0);
        student2.addGrade(10.0);
        student2.addGrade(13.5);

        student1.displayGrades();
        System.out.println(student1);

        student2.displayGrades();
        System.out.println(student2);
    }
}
