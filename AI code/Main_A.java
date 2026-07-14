import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;



class Student_A {

    private int studentId;
    private String studentName;
    private double gpa;

    public Student_A(int studentId, String studentName, double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.gpa = gpa;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "\nStudent ID : " + studentId +
               "\nStudent Name : " + studentName +
               "\nGPA : " + gpa;
    }
}



class Management {
    private ArrayList<Student_A> students;
    public Management() {
        students = new ArrayList<>();
    }

    public void addStudent(Student_A student) {
        for (Student_A s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                System.out.println("Student ID Already Exists");
                return;
            }
        }

        students.add(student);
        System.out.println("Student Added Successfully");
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Available");
            return;
        }

        for (Student_A student : students) {

            System.out.println(student);
            System.out.println("---------------------");

        }

    }

    public void searchById(int id) {
        for (Student_A student : students) {
            if (student.getStudentId() == id) {
                System.out.println(student);
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public void searchByName(String name) {
        boolean found = false;
        for (Student_A student : students) {
            if (student.getStudentName().equalsIgnoreCase(name)) {
                System.out.println(student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student Not Found");
        }
    }

    public void updateStudent(int id, String newName, double newGpa) {
        for (Student_A student : students) {
            if (student.getStudentId() == id) {
                student.setStudentName(newName);
                student.setGpa(newGpa);
                System.out.println("Student Updated Successfully");
                return;
            }
        }
		
        System.out.println("Student Not Found");
    }

    public void deleteStudent(int id) {
        for (Student_A student : students) {
            if (student.getStudentId() == id) {
                students.remove(student);
                System.out.println("Student Deleted Successfully");
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    public void sortStudents() {
        Collections.sort(students,Comparator.comparingInt(Student_A::getStudentId));
        System.out.println("Students Sorted Successfully");
    }

    public void displayStatistics() {
        System.out.println("Total Students : " + students.size());
        if (students.isEmpty()) {
            return;
        }
        double total = 0;
        for (Student_A student : students) {
            total += student.getGpa();
        }
        double average = total / students.size();
        System.out.printf("Average GPA : %.2f%n", average);
    }
}



public class Main_A {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Management management = new Management();
        int choice = 0;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Search Student By Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Sort Students By ID");
            System.out.println("8. Display Statistics");
            System.out.println("9. Exit");

            try {
                System.out.print("Enter Choice : ");
                choice = input.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID : ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter Student Name : ");
                        String name = input.nextLine();

                        System.out.print("Enter GPA : ");
                        double gpa = input.nextDouble();

                        management.addStudent(new Student_A(id, name, gpa));
                        break;

                    case 2:
                        management.displayStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID : ");
                        int searchId = input.nextInt();
                        management.searchById(searchId);
                        break;

                    case 4:
                        input.nextLine();
                        System.out.print("Enter Student Name : ");
                        String searchName = input.nextLine();
                        management.searchByName(searchName);
                        break;

                    case 5:
                        System.out.print("Enter Student ID : ");
                        int updateId = input.nextInt();
                        input.nextLine();
						
                        System.out.print("Enter New Name : ");
                        String newName = input.nextLine();

                        System.out.print("Enter New GPA : ");
                        double newGpa = input.nextDouble();

                        management.updateStudent(updateId,newName,newGpa);
                        break;

                    case 6:
                        System.out.print("Enter Student ID : ");
                        int deleteId = input.nextInt();
                        management.deleteStudent(deleteId);
                        break;

                    case 7:
                        management.sortStudents();
                        break;

                    case 8:
                        management.displayStatistics();
                        break;

                    case 9:
                        System.out.println("Program Ended");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
			
			catch (InputMismatchException e) {
                System.out.println("Invalid Input");
                input.nextLine();
            }
        } while (choice != 9);

        input.close();
    }
}