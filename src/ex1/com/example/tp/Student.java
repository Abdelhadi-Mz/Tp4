package ex1.com.example.tp;


public class Student {
    private static int counter = 0;
    private final int studentId;
    private String firstName;
    private String lastName;
    private double[] grades;
    private int gradeCount;

    public Student(String firstName, String lastName) {
        this.studentId = ++counter;
        this.firstName = firstName;
        this.lastName = lastName;
        this.grades = new double[5];
        this.gradeCount = 0;
    }

    public void addGrade(double grade) {
        if (gradeCount == grades.length) {
            double[] temp = new double[grades.length * 2];
            System.arraycopy(grades, 0, temp, 0, grades.length);
            grades = temp;
        }
        grades[gradeCount++] = grade;
    }

    public double calculateAverage() {
        if (gradeCount == 0) return 0.0;
        double sum = 0;
        for (int i = 0; i < gradeCount; i++) {
            sum += grades[i];
        }
        return sum / gradeCount;
    }

    public void displayGrades() {
        System.out.print("Grades of " + firstName + " " + lastName + " : ");
        for (int i = 0; i < gradeCount; i++) {
            System.out.print(grades[i]);
            if (i < gradeCount - 1) System.out.print(", ");
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "Student[studentId=" + studentId +
               ", firstName=" + firstName +
               ", lastName=" + lastName +
               ", average=" + String.format("%.2f", calculateAverage()) +
               "]";
    }
}

