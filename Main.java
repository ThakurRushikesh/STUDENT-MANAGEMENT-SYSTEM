import java.util.Scanner;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    manager.addStudent(new Student(id, name, course));

                    break;

                case 2:

                    manager.showAllStudents();

                    break;

                case 3:

                    System.out.print("Enter ID to search: ");

                    int searchId = sc.nextInt();

                    manager.searchStudent(searchId);

                    break;

                case 4:

                    System.out.print("Enter ID to delete: ");

                    int deleteId = sc.nextInt();

                    manager.deleteStudent(deleteId);

                    break;

                case 5:

                    System.out.println("Exiting...");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}