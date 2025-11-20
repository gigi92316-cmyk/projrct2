package project2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RegistrationStudent reg = new RegistrationStudent();

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Add New Student");
            System.out.println("2. Enter Marks for Student");
            System.out.println("3. Modify Mark");
            System.out.println("4. Display Student Details");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.println("Type:");
                System.out.println("1. Undergraduate");
                System.out.println("2. Graduate");
                int t = sc.nextInt();

                Student s;
                if (t == 1)
                    s = new UndergraduateStudent(name);
                else
                    s = new GraduateStudent(name);

                reg.addStudent(s);
                System.out.println("Student Added.\n");
            }

            else if (ch == 2) {
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                Student s = reg.getStudentByName(name);
                if (s == null) {
                    System.out.println("Student not found.\n");
                    continue;
                }

                System.out.print("How many subjects? ");
                int n = sc.nextInt();

                for (int i = 0; i < n; i++) {
                    System.out.print("Enter mark " + (i + 1) + ": ");
                    int m = sc.nextInt();
                    s.addMark(m);
                }

                System.out.println("Marks added.\n");
            }

            else if (ch == 3) {
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                Student s = reg.getStudentByName(name);
                if (s == null) {
                    System.out.println("Student not found.\n");
                    continue;
                }

                System.out.println("Current Marks: " + s.getMarks());
                System.out.print("Enter subject index to modify (1..n): ");
                int idx = sc.nextInt();

                System.out.print("Enter new mark: ");
                int nm = sc.nextInt();

                s.setMark(idx - 1, nm);
                System.out.println("Mark updated.\n");
            }

            else if (ch == 4) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                Student s = reg.getStudentByName(name);
                if (s == null) {
                    System.out.println("Student not found.\n");
                    continue;
                }

                System.out.println("Name: " + s.getName());
                System.out.println("Type: " + s.getType());
                System.out.println("Marks: " + s.getMarks());
                System.out.println("Status: " + (s.isPassed() ? "PASS" : "FAIL"));
                System.out.println();
            }

            else if (ch == 5) {
                reg.displayAll();
            }

            else if (ch == 6) {
                System.out.println("Goodbye!");
                break;
            }

            else {
                System.out.println("Invalid choice.\n");
            }
        }

        sc.close();
    }
}
