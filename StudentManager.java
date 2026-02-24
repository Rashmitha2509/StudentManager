import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, int roll, double marks) {
        students.add(new Student(name, roll, marks));
        System.out.println("Student added successfully!");
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void searchStudent(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.println("Student Found:");
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No records to calculate average.");
            return;
        }

        double sum = 0;
        for (Student s : students) {
            sum += s.getMarks();
        }

        double average = sum / students.size();
        System.out.println("Average Marks: " + average);
    }

    public void displayTopper() {
        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        System.out.println("Topper Details:");
        System.out.println(topper);
    }
}