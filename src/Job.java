/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public class Job implements Comparable<Job>{
    private int id;
    private String name;
    private SetInterface<Application> applicationList = new LinkedSet();

    public Job(String companyName) {
        this.name = companyName;
        this.applicationList = new LinkedSet<>();
    }

    public Job(int id) {
        this.id = id;
    }
    
    

    public Job(int id, String name) {
        this.id = id;
        this.name = name;
        this.applicationList = new LinkedSet<>();
    }
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SetInterface<Application> getApplicationList() {
        return applicationList;
    }

    public void setApplicationList(SetInterface<Application> applicationList) {
        this.applicationList = applicationList;
    }
    
     public void addApplication(Application a) {
        applicationList.insert(a);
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

        final Job other = (Job) obj;

        if (this.hashCode() != other.hashCode()) {
            return false;
        }

        return true;
    }
    
    public int hashCode(){
        return id;
    }
    
    public String toString(){
        return id + " " + name;
    }
    
    public int compareTo(Job o){
        return this.id - o.id;
    }
}
