package Model;

import java.sql.Date;
import java.time.LocalDate;

public class Students {
	private String studentId;
    private String fullName;
    private Date birthDate;
    private String major;
    private double gpa;
    private String className;

    public Students (String studentId, String fullName, Date date, String major, double gpa, String className) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.birthDate = date;
        this.major = major;
        this.gpa = gpa;
        this.className = className;
    }

   

	public String getStudentId() { 
    	return studentId; 
    }
   
    public String getFullName() {
    	return fullName; 
    }
    public Date getBirthDate() {
    	return birthDate; 
    }
    public String getMajor() {
    	return major;
    }
    public double getGpa() {
    	return gpa; 
    }
    public String getClassName() {
    	return className; 
    }
   
}


