import java.util.Scanner;

class Student {
    private int id;
    private int mark;
    private String name;
    private String type;

    Student(int id, String name, int mark, String type) {
        this.id = id;
        this.name = name;
        this.mark = mark;
        this.type = type;
    }

    int getId() {
        return id;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);

        if (mark >= 90) {
            System.out.println("Grade: A+");
        } else if (mark >= 80) {
            System.out.println("Grade: A");
        } else if (mark >= 70) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        if (type.equalsIgnoreCase("UG")) {
            System.out.println("Fees: 50000");
        } else {
            System.out.println("Fees: 70000");
        }
    }
}

public class mathu {

    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[10];
    static int count = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (count >= 10) {
                        System.out.println("Student limit reached!");
                        break;
                    }

                    System.out.print("Enter UG/PG: ");
                    String type = sc.next();

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Mark: ");
                    int mark = sc.nextInt();

                    students[count] = new Student(id, name, mark, type);
                    count++;

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No students available.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            students[i].display();
                            System.out.println("----------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == searchId) {
                            students[i].display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == deleteId) {

                            for (int j = i; j < count - 1; j++) {
                                students[j] = students[j + 1];
                            }

                            students[count - 1] = null;
                            count--;

                            System.out.println("Student Deleted Successfully!");
                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
