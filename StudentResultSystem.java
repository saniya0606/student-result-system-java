import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int javaMarks;
    int pythonMarks;
    int dbmsMarks;
    int total;
    double percentage;

    // Method to calculate result
    void calculateResult() {
        total = javaMarks + pythonMarks + dbmsMarks;
        percentage = total / 3.0;
    }

    // Method to display result
    void displayResult() {
        System.out.println("----------------------------");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Java: " + javaMarks);
        System.out.println("Python: " + pythonMarks);
        System.out.println("DBMS: " + dbmsMarks);
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 75) {
            System.out.println("Grade: A");
        } else if (percentage >= 60) {
            System.out.println("Grade: B");
        } else if (percentage >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
        System.out.println("----------------------------");
    }
}

public class StudentResultSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Student Result System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();

                    System.out.print("Enter Name: ");
                    s.name = sc.next();

                    System.out.print("Enter Roll No: ");
                    s.rollNo = sc.nextInt();

                    System.out.print("Enter Java Marks: ");
                    s.javaMarks = sc.nextInt();

                    System.out.print("Enter Python Marks: ");
                    s.pythonMarks = sc.nextInt();

                    System.out.print("Enter DBMS Marks: ");
                    s.dbmsMarks = sc.nextInt();

                    s.calculateResult();

                    students.add(s);

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        for (Student st : students) {
                            st.displayResult();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No to Search: ");
                    int roll = sc.nextInt();
                    boolean found = false;

                    for (Student st : students) {
                        if (st.rollNo == roll) {
                            st.displayResult();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}