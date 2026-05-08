
import java.text.ParseException;
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public class StudentClient {
    
      private StudentManager m  = new StudentManager();
    private Scanner kbInput = new Scanner(System.in);
    
     public void runApp(){

        int choice = 0;
        do{
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update student");
            System.out.println("4. Delete Student");
            System.out.println("5. View Students");
            System.out.println("6. Manage Student's job applications");
            System.out.println("Type -1 to exit the system");
            System.out.print("Enter choice : ");    

            choice = kbInput.nextInt();
            kbInput.nextLine();//buffer
            
            switch(choice){
                case 1 : m.addStudent();break;
                case 2: m.findStudent();break;
                case 3: m.updateStudent();break;
                case 4: m.removeStudent();break;
                case 5: m.viewStudents();break;
                case 6: m.manageApplications();break;
                case -1: System.out.println("Sytem shut down");;break;
                default: System.out.println("Incorrect input");
            }            
        }while(choice!=-1);
    }
    
     
    public static void main(String[] args) {
        new StudentClient().runApp();
    }
}
