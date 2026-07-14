import java.util.Scanner;

class Student_A{
    int studentID;
    String studentName;

    public Student_A(int studentID, String studentName){
        this.studentID = studentID;
        this.studentName = studentName;
    }

    public int getStudentID(){
        return studentID;
    }

    public String getStudentName(){
        return studentName;
    }

    public void displayStudent(){
        System.out.println("Student ID: " + getStudentID());
        System.out.println("Student Name: " + getStudentName());
    }
}

class Management{
    Student_A[] students;

    public Management(int size){
        students = new Student_A[size];
    }

    public void addStudent(Student_A s, int index){
        students[index] = s;
    }

    public void displayStudents(int totalStudents){
        if (totalStudents == 0) {
            System.out.println("No Students Available");
        }
        else {
            for (int i = 0; i < totalStudents; i++) {
                students[i].displayStudent();
            }
        }
    }

    public void searchStudent(int id, int totalStudents) {
        boolean found = false;

        for (int i = 0; i < totalStudents; i++) {
            if (students[i].studentID == id) {
                students[i].displayStudent();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Student Not Found");
        }
    }
}

public class Main_A {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number of Students : ");
        int size = input.nextInt();

        Management management = new Management(size);

        int count = 0;
        int choice;

        do {
            System.out.println("Student Management System");
            System.out.println("-------------------------");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    if (count < size) {
                        System.out.print("Enter Student ID : ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter Student Name : ");
                        String name = input.nextLine();
                        Student_A s = new Student_A(id, name);

                        management.addStudent(s, count);
                        count++;
                        System.out.println("Student Added Successfully");
                    } else {
                        System.out.println("Maximum Number of Students Reached");
                    }
                    break;

                case 2:
                    management.displayStudents(count);
                    break;

                case 3:
                    System.out.print("Enter Student ID : ");
                    int searchId = input.nextInt();
                    management.searchStudent(searchId, count);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 4);
    }
}
