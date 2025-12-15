package com.student.performance;

	import java.util.Map;
	import java.util.Objects;

	public class StudentInfo {
	    private int studentId;
	    private String name;
	    private double cgpa;
	    private Map<String, Integer> subjects;

	    public StudentInfo(int studentId, String name, double cgpa, Map<String, Integer> subjects) {
	        this.studentId = studentId;
	        this.name = name;
	        this.cgpa = cgpa;
	        this.subjects = subjects;
	    }

	    public int getStudentId() {
	        return studentId;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getCgpa() {
	        return cgpa;
	    }

	    public Map<String, Integer> getSubjects() {
	        return subjects;
	    }

	    @Override
	    public boolean equals(Object obj) {
	        if (this == obj) return true;
	        if (obj == null || getClass() != obj.getClass()) return false;
	        StudentInfo student = (StudentInfo) obj;
	        return studentId == student.studentId;
	    }

	  
	    public int hashCode() {
	        return Objects.hash(studentId);
	    }

	   
	    public String toString() {
	        return "Student ID: " + studentId + ", Name: " + name + ", CGPA: " + cgpa + ", Subjects: " + subjects;
	    }
	}


