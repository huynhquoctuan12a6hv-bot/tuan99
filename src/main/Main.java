package main;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import DAO.StudentDAO;
import Model.Students;
import Until.Validator;

public class Main {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("1. Add student");
            System.out.println("2. Delete student");
            System.out.println("3. Show all students");
            System.out.println("4. Show students by class");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Student ID: ");
                    String studentId = sc.nextLine();

                    if (!Validator.checkStudentId(studentId)) {
                        System.out.println("Invalid ID!");
                        break;
                    }

                    System.out.print("Full name: ");
                    String fullName = Validator.normalizeName(sc.nextLine());

                    System.out.print("Birth year: ");
                    int y = sc.nextInt();

                    System.out.print("Birth month: ");
                    int m = sc.nextInt();

                    System.out.print("Birth day: ");
                    int d = sc.nextInt();
                    sc.nextLine();

                    // tạo LocalDate
                    LocalDate birthLocal = LocalDate.of(y, m, d);

                    // kiểm tra tuổi
                    if (!Validator.checkAge(birthLocal)) {
                        System.out.println("Invalid age!");
                        break;
                    }

                    // chuyển sang java.sql.Date để lưu database
                    Date birth = Date.valueOf(birthLocal);

                    System.out.print("Major (CNTT/KTPM): ");
                    String major = sc.nextLine();

                    if (!Validator.checkMajor(major)) {
                        System.out.println("Invalid major!");
                        break;
                    }

                    System.out.print("GPA: ");
                    double gpa = sc.nextDouble();
                    sc.nextLine();

                    if (!Validator.checkGPA(gpa)) {
                        System.out.println("Invalid GPA!");
                        break;
                    }

                    System.out.print("Class: ");
                    String className = sc.nextLine();

                    Students s = new Students(studentId, fullName, birth,  major,  gpa,  className);

                    dao.addStudent(s);

                    System.out.println("Added successfully!");

                    break;

                case 2:

                    System.out.print("Enter ID to delete: ");
                    String deleteId = sc.nextLine();
                    dao.deleteStudent(deleteId);

                    break;

                case 3:

                    List<Students> list = dao.getAllStudents();

                    for (Students st : list) {
                        System.out.println(st.getStudentId() + " | " +
                                st.getFullName() + " | " +
                                st.getBirthDate() + " | " +
                                st.getMajor() + " | " +
                                st.getGpa() + " | " +
                                st.getClassName());
                    }

                    break;

                case 4:

                    System.out.print("Enter class name: ");
                    String cls = sc.nextLine();

                    List<Students> listClass = dao.getStudentsByClass(cls);

                    for (Students st : listClass) {
                        System.out.println(st.getStudentId() + " | " + st.getFullName());
                    }

                    break;

                case 0:
                    System.exit(0);
            }
        }
    }

}
