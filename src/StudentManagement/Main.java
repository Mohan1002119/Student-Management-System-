package StudentManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       StudentService studentService = new StudentService();

       while(true){
           System.out.println("\n===== Student Management System =====");
           System.out.println("1. Add Student");
           System.out.println("2. View All Students");
           System.out.println("3. Search Student");
           System.out.println("4. Update Student");
           System.out.println("5. Delete Student");
           System.out.println("6. Exit");
           System.out.print("Enter Your Choice:");
           int choice = sc.nextInt();

           switch(choice){
               case 1:
                   studentService.addStudent();
                   break;
               case 2:
                   studentService.viewStudents();
                   break;
               case 3:
                   studentService.searchStudent();
                   break;
               case 4:
                   studentService.updateStudent();
                   break;
               case 5:
                   studentService.deleteStudent();
                   break;
               case 6:
                   System.out.println("Exit........");
                   System.exit(0);
           }
       }
    }
}