import java.util.Scanner;

import dao.StudentDaoInterface;
import dao.studentDao;
import model.student;

public class client {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        StudentDaoInterface dao = new studentDao();
        System.out.println("Welcome to Student Management System");
        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Show All Student");
            System.out.println("3. Show Student By Id");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sr.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Add Student");
                    System.out.println("Enter Student Name: ");
                    String name = sr.next();
                    System.out.println("Enter College Name: ");
                    String clgName = sr.next();
                    System.out.println("Enter City: ");
                    String city = sr.next();
                    System.out.print("Enter Percentage: ");
                    Double percentage = sr.nextDouble();
                    student s = new student(name, clgName, city, percentage);
                    boolean ans = dao.insertStudent(s);
                    if (ans) {
                        System.out.println("Student Added Successfully");
                    } else {
                        System.out.println("Student Not Added");
                    }
                    break;
                case 2:
                    System.out.println("Show all Students");
                    dao.showAllStudent();
                    break;
                case 3:
                    System.out.println("Get student based on rollnumber");
                    System.out.println("enter rollnumber");
                    int roll = sr.nextInt();
                    boolean f = dao.showStudentById(roll);
                    if (f) {
                        System.out.println("Student Found");
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;
                case 4:
                    System.out.println("Delete Student");
                    System.out.println("Enter Roll No to delete: ");
                    int rollnumber = sr.nextInt();
                    boolean ff = dao.deleteStudent(rollnumber);
                    if (ff) {
                        System.out.println("Student Deleted Successfully");
                    } else {
                        System.out.println("Student Not Deleted");
                    }
                    break;
                case 5:
                    System.out.println("Update the student");
                    System.out.println("\n1.Update name\n2.Update clgName");
                    System.out.println("enter your choice");
                    int choice = sr.nextInt();
                    if (choice == 1) {
                        System.out.println("enter roll number");
                        int rnum = sr.nextInt();
                        System.out.println("Enter new name");
                        String sname = sr.next();
                        student std = new student();
                        std.setName(sname);
                        boolean flag = dao.updateStudent(rnum, sname, choice, std);
                        if (flag)
                            System.out.println("Name updated successfully");
                        else
                            System.out.println("Something went wrong...");
                    } else if (choice == 2) {
                        System.out.println("enter roll number");
                        int rnum = sr.nextInt();
                        System.out.println("Enter new college name");
                        String cname = sr.next();
                        student std = new student();
                        std.setClgName(cname);
                        boolean flag = dao.updateStudent(rnum, cname, choice, std);
                        if (flag)
                            System.out.println("College name updated successfully");
                        else
                            System.out.println("Something went wrong...");
                    } else {
                        System.out.println("Invalid choice");
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }
}