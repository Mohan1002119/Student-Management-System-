package StudentManagement;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.SortedMap;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent(){

        System.out.print("Enter The StudentId:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the Student Name:");
        String name = sc.nextLine();

        System.out.print("Enter the Student Age:");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the Course Name:");
        String course = sc.nextLine();

        Student student = new Student(id,name,age,course);
        students.add(student);

        System.out.println("Student Added Successfully!");
    }

    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No Students Found");
            return;
        }

        for(Student s : students){
            s.display();
        }
    }

    public void searchStudent(){
        System.out.println("Enter id to Search:");
        int id = sc.nextInt();

        for(Student s : students){
            if(s.getId()==id){
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    public void updateStudent(){
        System.out.print("Enter the Id of Student for Updation:");
        int id = sc.nextInt();
        sc.nextLine();
        for(Student s : students){
            if(s.getId()==id){
                System.out.print("Enter the New name");
                s.setName(sc.nextLine());

                System.out.print("Enter the new Age:");
                s.setAge(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter the new Course:");
                s.setCourse(sc.nextLine());

                System.out.println("Updated Successfully!");
                return;
            }

        }
        System.out.println("Student not Found");
    }

    public void deleteStudent(){
        System.out.println("Enter the ID to delete Student:");
        int id = sc.nextInt();

        for(int i = 0; i < students.size(); i++){
            if(students.get(i).getId() == id){
                students.remove(i);
                System.out.println("Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found");
    }
}
