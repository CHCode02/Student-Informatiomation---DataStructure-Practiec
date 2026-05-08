/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public class Student implements Comparable<Student>{
    private int id;
    private String name;
    private String ic;
    private double cgpa;
     private SetInterface<Application> appliedJobs = new LinkedSet<Application>();
   private static int counter = 0;
    

    public Student(String studentName, String ic) {
        this.name = studentName;
        this.ic = ic;
        cgpa = 0.0;
    }

    public Student(int id) {
        this.id = id;
    }

    
    
    public Student(int id, String name, String ic, double cgpa) {
        this.id = id;
        this.name = name;
        this.ic = ic;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    

    public String getStudentName() {
        return name;
    }

    public void setStudentName(String studentName) {
        this.name = studentName;
    }

    public String getIc() {
        return ic;
    }

    public void setIc(String ic) {
        this.ic = ic;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public SetInterface<Application> getApplyJob() {
        return appliedJobs;
    }

    public void setApplyJob(SetInterface<Application> applyJob) {
        this.appliedJobs = applyJob;
    }
    
    public void addApplication(Application a) {
        appliedJobs.insert(a);
    }
    
    public void removeApplication(Application a) {
        appliedJobs.remove(a);
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Student other = (Student) obj;
        return true;
    }
    
    public String toString(){
        return "Student ID :" + id + "\n" + "Name :" + name + "\n" + "IC : " + ic ;
    }

    //avoid redundant student by ic 
    @Override 
    public int compareTo(Student o){
        return this.ic.compareTo(o.ic);
    }
     
     
}


