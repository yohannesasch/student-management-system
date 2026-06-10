import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private int age;
    private String department;
    private double gpa;

    public Student(int id, String name, int age, String department, double gpa) {
        this.id =id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.gpa = gpa;
    }
    public int getId() {
        return this.id;
    }
    public double getGpa() {
        return this.gpa;
    }
    public void viewStudents(){
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("GPA: " + gpa);
    }
    public void updateDetails(String department, double gpa) {
        this.department = department;
        this.gpa = gpa;
    }
}

class StudentManager{
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student stud) {

        students.add(stud);
        System.out.println(
                "Total Students: " + students.size());

    }
    public void displayStudents(){
        if(students.isEmpty()){
            System.out.println("There is no students in the system");
            return;
        }
        System.out.println("STUDENT LIST");
        for(Student stud : students){
            stud.viewStudents();
        }
    }
    public Student searchStudent(int searchid){
        for(Student stud : students){
            if(stud.getId() == searchid)
                return stud;
        }
        return null;
    }
    public boolean removeStudent(int removeid){
        for(int i =0;i<students.size();i++){
            if(students.get(i).getId() == removeid){
                students.remove(i);
                return true;
            }
        }
        return false;
    }
    public boolean updateStudent(int updateid, String newDept, double newGpa){
        Student stud = searchStudent(updateid);
        if(stud != null){
            stud.updateDetails(newDept, newGpa);
            return true;
        }
        return false;
    }
    public Student getHighestgpa(){
        if(students.isEmpty()){
            System.out.println("There is no students in the system");
            return null;
        }
        Student highest = students.get(0);
        for(Student stud : students){
            if(stud.getGpa() > highest.getGpa()){
                highest = stud;
            }
        }
        return highest;
    }
    }


public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean loop = true;



        while(loop){
            System.out.println("``````STUDENT MANAGEMENT MENU`````");
            System.out.println("1. Add Student\n2. View Student\n3. Search Students\n4. Delete Student\n5, Update Student\n6, Highest GPA\n7, Exit ");
            int choice = in.nextInt();

            switch (choice){
                case 1:
                    System.out.println("ADD STUDENT");
                    System.out.print("Enter Student ID: ");
                    int id = in.nextInt();
                    in.nextLine();

                    if(manager.searchStudent(id) != null){
                        System.out.println("Student with ID " + id + " already exists");
                        break;
                    }

                    System.out.print("Enter Student name: ");
                    String name = in.nextLine();
                    System.out.print("Enter Student age: ");
                    int age = in.nextInt();
                    in.nextLine();
                    System.out.print("Enter Student department: ");
                    String department = in.nextLine();
                    System.out.print("Enter Student gpa: ");
                    double gpa = in.nextDouble();
                    manager.addStudent(new Student(id,name,age,department,gpa));
                    System.out.println("Student added successfully");
                    break;

                case 2:
                    System.out.println("VIEW STUDENTS");
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.println("SEARCH STUDENTS");
                    System.out.println("Enter Student ID: ");
                    int searchid = in.nextInt();
                    Student found = manager.searchStudent(searchid);
                    if(found != null){
                        System.out.println("Student found successfully");
                        found.viewStudents();
                    }else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    System.out.println("DELETE STUDENT");
                    System.out.println("Enter Student ID: ");
                    int deleteid = in.nextInt();
                    boolean deleted = manager.removeStudent(deleteid);
                    if(deleted){
                        System.out.println("Student deleted successfully");
                    }else{
                        System.out.println("Student not found");
                    }
                    break;
                case 5:
                    System.out.println("UPDATE STUDENTS");
                    System.out.print("Enter Student ID to update: ");
                    int updateid = in.nextInt();
                    in.nextLine();

                    if(manager.searchStudent(updateid) == null){
                        System.out.println("Student not found");
                        break;
                    }
                    System.out.println("Enter new Department: ");
                    String newDept = in.nextLine();
                    System.out.println("Enter new GPA: ");
                    double newGpa = in.nextDouble();

                    manager.updateStudent(updateid,newDept,newGpa);
                    System.out.println("Student updated successfully");
                    break;
                case 6:
                    System.out.println("hIGHEST GPA");
                    Student highestGpa = manager.getHighestgpa();
                    if(highestGpa != null){
                        System.out.println("Student with Highest GPA: ");
                        highestGpa.viewStudents();
                    }else
                        System.out.println("Student not found");
                    break;

                case 7:
                    System.out.println("EXIT");
                    loop = false;
                    break;

                default:
                    System.out.println("Invalid choice");


            }
        }
        in.close();
    }
}