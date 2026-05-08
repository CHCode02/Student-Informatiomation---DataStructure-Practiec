
import java.util.Date;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public class Application implements Comparable<Application>{
    private int studentId;
    private int jobId;
    private String status; //1 viewed, pending, short listed

    public Application(int studentId, int jobId) {
        this.jobId = jobId;
        this.studentId = studentId;
        this.status = "Pending";
    }

    public Application(int studentId, int jobId, String status) {
        this.studentId = studentId;
        this.jobId = jobId;
        this.status = status;
    }

    
    
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

        final Application other = (Application) obj;

        if (this.jobId != other.jobId) {
            return false;
        }

        return true;
    }
    
    public String toString(){
        return String.valueOf(studentId) +  " " +  jobId + " " + status ;
    }
    
    public int hashCode(){
        return jobId;
    }
    
    //avoid one student spamming to apply the same job
   @Override public int compareTo(Application o)
    {
        if(this.studentId == o.studentId && this.jobId == o.jobId){
            return 0;
        }
        else{
            return -1;
        }
       
    }
    
    
}
