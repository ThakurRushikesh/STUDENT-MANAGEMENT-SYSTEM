import java.util.*;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student Added Successfully");
    }

    // Show All Students
    public void showAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student found");
        } else {

            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // Search Student
    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student not found");
    }

    // Delete Student
    public void deleteStudent(int id) {

        students.removeIf(s -> s.getId() == id);

        System.out.println("Student deleted");
    }

    // Getter
    public List<Student> getStudents() {
        return students;
    }
}