import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

System.out.println("1. Add Student");
System.out.println("2. View Students");
System.out.println("3. Search Student");
System.out.println("4. Exit");
System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    students.add(new Student(id, name, age, course));

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    System.out.println("\nStudent Records");
                    System.out.println("----------------");

                    for (Student s : students) {
                        System.out.println("ID: " + s.getId());
                        System.out.println("Name: " + s.getName());
                        System.out.println("Age: " + s.getAge());
                        System.out.println("Course: " + s.getCourse());
                        System.out.println();
                    }
                    break;
                case 3:
    System.out.print("Enter Student ID to Search: ");
    int searchId = sc.nextInt();

    boolean found = false;

    for (Student s : students) {
        if (s.getId() == searchId) {
            System.out.println("Student Found!");
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Age: " + s.getAge());
            System.out.println("Course: " + s.getCourse());
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found!");
    }
    break;
              case 4:
    System.out.print("Enter Student ID to Delete: ");
    int deleteId = sc.nextInt();

    boolean deleted = false;

    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).getId() == deleteId) {
            students.remove(i);
            deleted = true;
            System.out.println("Student Deleted Successfully!");
            break;
        }
    }

    if (!deleted) {
        System.out.println("Student Not Found!");
    }
    break;   
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}