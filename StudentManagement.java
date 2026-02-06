import java.util.Scanner;

public class StudentManagement {

    static String[] nameArr = new String[20];
    static String[] rollArr = new String[20];
    static String[] courseArr = new String[20];
    static String[] classArr = new String[20];
    static String[] contactArr = new String[20];
    static int total = 0;

    static Scanner sc = new Scanner(System.in);

    // ADD STUDENT
    static void enter() {
        System.out.print("How many students do you want to enter: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (total + choice > 20) {
            System.out.println("Only 20 students allowed!");
            return;
        }

        for (int i = total; i < total + choice; i++) {
            System.out.println("\nEnter data of student " + (i + 1));

            System.out.print("Enter name: ");
            nameArr[i] = sc.nextLine();

            System.out.print("Enter roll no: ");
            rollArr[i] = sc.nextLine();

            System.out.print("Enter course: ");
            courseArr[i] = sc.nextLine();

            System.out.print("Enter class: ");
            classArr[i] = sc.nextLine();

            System.out.print("Enter contact: ");
            contactArr[i] = sc.nextLine();
        }
        total += choice;
    }

    // SHOW STUDENTS
    static void show() {
        if (total == 0) {
            System.out.println("No data available!");
            return;
        }

        for (int i = 0; i < total; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Name    : " + nameArr[i]);
            System.out.println("Roll No : " + rollArr[i]);
            System.out.println("Course  : " + courseArr[i]);
            System.out.println("Class   : " + classArr[i]);
            System.out.println("Contact : " + contactArr[i]);
        }
    }

    // SEARCH STUDENT
    static void search() {
        System.out.print("Enter roll number to search: ");
        String roll = sc.nextLine();

        for (int i = 0; i < total; i++) {
            if (rollArr[i].equals(roll)) {
                System.out.println("\nStudent Found:");
                System.out.println("Name    : " + nameArr[i]);
                System.out.println("Course  : " + courseArr[i]);
                System.out.println("Class   : " + classArr[i]);
                System.out.println("Contact : " + contactArr[i]);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // UPDATE STUDENT
    static void update() {
        System.out.print("Enter roll number to update: ");
        String roll = sc.nextLine();

        for (int i = 0; i < total; i++) {
            if (rollArr[i].equals(roll)) {
                System.out.print("Enter new name: ");
                nameArr[i] = sc.nextLine();

                System.out.print("Enter new course: ");
                courseArr[i] = sc.nextLine();

                System.out.print("Enter new class: ");
                classArr[i] = sc.nextLine();

                System.out.print("Enter new contact: ");
                contactArr[i] = sc.nextLine();

                System.out.println("Student data updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // DELETE STUDENT
    static void delete() {
        System.out.print("Enter roll number to delete: ");
        String roll = sc.nextLine();

        for (int i = 0; i < total; i++) {
            if (rollArr[i].equals(roll)) {
                for (int j = i; j < total - 1; j++) {
                    nameArr[j] = nameArr[j + 1];
                    rollArr[j] = rollArr[j + 1];
                    courseArr[j] = courseArr[j + 1];
                    classArr[j] = classArr[j + 1];
                    contactArr[j] = contactArr[j + 1];
                }
                total--;
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // MAIN METHOD
    public static void main(String[] args) {
        int ch;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add student");
            System.out.println("2. Show students");
            System.out.println("3. Search student");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: enter(); break;
                case 2: show(); break;
                case 3: search(); break;
                case 4: update(); break;
                case 5: delete(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (ch != 6);
    }
}
