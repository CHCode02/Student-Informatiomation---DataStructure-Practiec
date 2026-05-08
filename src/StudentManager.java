
import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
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
public class StudentManager {
    private SetInterface<Job> jobList = new LinkedSet<>();
    private SetInterface<Student> studentList = new LinkedSet<>();
    
    private Scanner scanner = new Scanner(System.in);
            
    //constructor -- dummy data for initial owners & initial cars
    public StudentManager(){
        
        int id;
        int largestId = 0; // find largest id to be able to initizlize the counter of the adt
        String name;
        int studentId;
        String date;
        Date appDate;
        Student student;
        double cgpa;
        String ic,status;
        try {
            File students = new File("src/studentDatabase.txt");
            Scanner studentReader = new Scanner(students);
            studentReader.useDelimiter("-|\n");
            
            File applications = new File("src/applicationDatabase.txt");
            

             while (studentReader.hasNext()) {
                 id = Integer.parseInt(studentReader.next());
                 if(id > largestId){
                     largestId = id; //find the largest student id
                 }
                 name = studentReader.next();
                 ic = studentReader.next();
                 cgpa = Double.parseDouble(studentReader.next());
                 
                 student = new Student(id,name,ic,cgpa);
                 Scanner applicationReader = new Scanner(applications);
                 applicationReader.useDelimiter("-|\n");

                 while(applicationReader.hasNext()){
                     if(Integer.parseInt(applicationReader.next()) == id){
                        
                         studentId = Integer.parseInt(applicationReader.next());      
                         status = applicationReader.next();
                         student.addApplication(new Application(id, studentId,status));
                  
                     }
                     else{
                         applicationReader.next();
                         applicationReader.next();

                     }
                     
                 }
                 

                 studentList.insert(student);                 
             }
             studentList.initializeIdGenerator(largestId,10000);
             studentReader.close();
             
             File jobs = new File("src/JobDatabase.txt");
            Scanner jobReader = new Scanner(jobs);
            jobReader.useDelimiter("-|\n");
            largestId = 0;
            
            while (jobReader.hasNext()) {
                
                 id = Integer.parseInt(jobReader.next());
                 name = jobReader.next();
                 
                 if(id > largestId){
                     largestId = id;
                 }
                 
                 jobList.insert(new Job(id,name));     
           
            }
            jobReader.close();
            jobList.initializeIdGenerator(largestId,20000);
        }catch(FileNotFoundException e) {
            
        }
        
    }
    
     public void viewStudents(){
        Iterator students = studentList.getIterator();
       
        while(students.hasNext()){
            Student student = (Student)students.next();
            System.out.println(student.toString());
            System.out.println("====================Application List====================");
            Iterator applications = student.getApplyJob().getIterator();
            while(applications.hasNext()){
                System.out.println(applications.next().toString());
            }
            System.out.println("========================================================");
            
        }
    }
     
     
     public void viewJobs(){
        Iterator jobs = jobList.getIterator();
       
        while(jobs.hasNext()){
            Job job = (Job)jobs.next();
            System.out.println(job.toString());
        
            
        }
    }
     
     public void addStudent(){
         System.out.print("Enter student name : ");
         String name = scanner.next();
         System.out.print("Enter ic : ");
         String ic = scanner.next();
         
         Student student = new Student(name,ic);
         if(studentList.insert(student)){
             System.out.println("Added succesfully");
             //only set id after successful add
             //student id start from 1000
             student.setId(10000 + studentList.idGenerator());
         }
         else{
             System.out.println("Student exist");
         }
     }
     
     public void addJob(){
         System.out.println("Enter job name : ");
         String name = scanner.next();
         
         Job job = new Job(name);
         if(jobList.insert(job)){
             System.out.println("Added succesfully");
             //only set id after successful add
             //student id start from 1000
             job.setId(20000 + jobList.idGenerator());
         }
         else{
             System.out.println("An error has occured");
         }
     }
     
     
     
     public void manageApplications(){
         
         try{
             int choice = 0;
            System.out.print("Enter student id : ");
            int studentId = scanner.nextInt();
            scanner.nextLine();//buffer
            
             Student student = studentList.getEntry(studentId);
             
             
             do{
                 Iterator applications = student.getApplyJob().getIterator();
                System.out.println(student.toString());
                System.out.println("====================Application List====================");
                while(applications.hasNext()){
                   System.out.println(applications.next().toString());
                }
                System.out.println("========================================================");
                System.out.println("1. Add application");
                System.out.println("2. Remove application");
                System.out.println("Type -1 to return previous menu");
                System.out.print("Enter choice : ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch(choice){
                    case 1: addApplicationToStudent(student);break;
                    case 2: removeApplicationFromStudent(student);break;
                    case -1: break;
                    default: System.out.println("Invalid choice");
                }
             }while(choice != -1);
             
         }catch(RecordNotFoundException e){
             System.out.println(e.toString());
         }
     }
     
     public void findStudent(){
         Student student = null;
         boolean found = false;
         System.out.print("Enter the student id : ");
         int input  = scanner.nextInt();
         
         Iterator it = studentList.getIterator();
         
         while(it.hasNext()){
             student = (Student)it.next();
             if(student.hashCode() == input){
                 found = true;
                break;
             }
         }
         
         if(found){
            System.out.println(student.toString());
         }
         else{
            System.out.println("Record not found");
         }
     }
     
     public void removeStudent(){
        
         try{
         System.out.print("Enter the student id : ");
         int input  = scanner.nextInt();
          Student student = studentList.getEntry(input);
          studentList.remove(student);
         }catch(RecordNotFoundException e){
             System.out.println(e.toString());
         }
     }
     
     public void addApplicationToStudent(Student student){
        
        
        try{
            System.out.print("Enter Job ID : ");
        int jobId = scanner.nextInt();
        scanner.nextLine();//buffer
        //search car in existing car list
        Job job = jobList.getEntry(new Job(jobId));
        
      
            Application application = new Application(student.getId(), jobId);

            if(!student.getApplyJob().contain(application)){
            student.addApplication(application);
            }
            else{
                System.out.println("Application exist");
            }
            }catch(RecordNotFoundException e){
            System.out.println(e.toString());
        }
        
    }
     
      public void removeApplicationFromStudent(Student student){
        
        
        try{
            System.out.print("Enter Job ID : ");
            int jobId = scanner.nextInt();
            scanner.nextLine();//buffer
            Job job = jobList.getEntry(new Job(jobId));
        
      
            Application application = new Application(student.getId(), jobId);
            if(student.getApplyJob().contain(application)){
                student.removeApplication(application);
            }
            else{
                System.out.println("Application already deleted");
            }
        }catch(RecordNotFoundException e){
            System.out.println(e.toString());
        }
        
      }
     
      public void updateStudent(){
          try{
          System.out.print("Enter student id : ");
            int studentId = scanner.nextInt();
            scanner.nextLine();//buffer
            
             Student student = studentList.getEntry(studentId);
             int input;
             do{
              System.out.println("=====Student detail=====");
              System.out.println("1. Name : " + student.getStudentName());
              System.out.println("2. CGPA : " + student.getCgpa());
                 System.out.println("Type -1 to return");
              System.out.print("Enter field to change : ");
              input = scanner.nextInt();
              scanner.nextLine();
              if(input == 1){
                  System.out.print("Enter new name : ");
                  String newName = scanner.next();
                  student.setStudentName(newName);
              }
              else if(input == 2){
                  System.out.print("Enter new CGPA : ");
                  double newCgpa= scanner.nextDouble();
                  student.setCgpa(newCgpa);
              }
             }while(input != -1);
          }catch(RecordNotFoundException e){
              System.out.println(e.toString());
          }
          
      }
     
    
}
