package project2;

import java.util.ArrayList;

public class RegistrationStudent {

    private ArrayList<Student> list = new ArrayList<>();

    public void addStudent(Student s) {
        list.add(s);
    }

    public Student getStudentByName(String name) {
        for (Student s : list) {
            if (s.getName().equalsIgnoreCase(name))
                return s;
        }
        return null;
    }

    public void displayAll() {
        if (list.isEmpty()) {
            System.out.println("No students found.\n");
            return;
        }

        for (Student s : list) {
            System.out.println("-------------------------------");
            System.out.println("Name: " + s.getName());
            System.out.println("Type: " + s.getType());
            System.out.println("Marks: " + s.getMarks());
            System.out.println("Status: " + (s.isPassed() ? "PASS" : "FAIL"));
        }
        System.out.println();
    }
}
