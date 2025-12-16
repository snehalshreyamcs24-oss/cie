
import java.util.Scanner;


class AgeException extends Exception {
    AgeException(String message) {
        super(message);
    }
}

package College;

class Student {
    String usn;
    String studname;
    int studage;
    int studsem;

    
    void acceptDetails() throws AgeException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        studname = sc.nextLine();

        System.out.print("Enter Age: ");
        studage = sc.nextInt();

        if (studage < 4 || studage > 24) {
            throw new AgeException("Age must be between 4 and 24");
        }

        System.out.print("Enter Semester: ");
        studsem = sc.nextInt();
    }

    
    void displayDetails() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + studname);
        System.out.println("Age: " + studage);
        System.out.println("Semester: " + studsem);
    }
}


public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();
            try {
                System.out.println("\nEnter details of student " + (i + 1));
                s[i].acceptDetails();
            } catch (AgeException e) {
                System.out.println("Error: " + e.getMessage());
                i--; 
                
            }
        }

        System.out.println("\nStudent Details:");
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            s[i].displayDetails();
        } 

    }
}

