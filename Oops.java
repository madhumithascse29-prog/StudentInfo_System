import java.util.*;
class StudentInfo {
    String name;
    int age;
    String department;
    long registernumber;
    String email;
    String bloodgroup;
    String parentname;
    StudentInfo(String name, int age, String department, long registernumber,String email, String bloodgroup, String parentname) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.registernumber = registernumber;
        this.email = email;
        this.bloodgroup = bloodgroup;
        this.parentname = parentname;
    }
    void displayStudentDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Register number: " + registernumber);
        System.out.println("Email: " + email);
        System.out.println("Blood group: " + bloodgroup);
        System.out.println("Parent name: " + parentname);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the details of Student Info Manager");
        int n = s.nextInt();
        s.nextLine(); 
        StudentInfo[] details = new StudentInfo[n];
        for (int i = 0; i < n; i++) {
            String name = s.nextLine();
            int age = s.nextInt();
            s.nextLine(); 
            String department = s.nextLine();
            long registernumber = s.nextLong();
            s.nextLine(); 
            String email = s.nextLine();
            String bloodgroup = s.nextLine();
            String parentname = s.nextLine();
            details[i] = new StudentInfo(name, age, department, registernumber, email, bloodgroup, parentname);
        }
        for (int j = 0; j < n; j++) {
          System.out.println("Enter details of Student " + (j + 1));
            details[j].displayStudentDetails();
        }
    }
}
