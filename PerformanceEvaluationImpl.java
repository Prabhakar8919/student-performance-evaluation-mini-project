	package com.student.performance;

	import java.util.List;
	import java.util.stream.Collectors;

	public class PerformanceEvaluationImpl implements PerformanceEvaluation {
	    private List<StudentInfo> students;

	    public PerformanceEvaluationImpl(List<StudentInfo> students) {
	        this.students = students;
	    }

	    @Override
	    public void compareStudents(StudentInfo s1, StudentInfo s2) {
	        System.out.println("Comparing Students:");
	        System.out.println(s1);
	        System.out.println(s2);
	    }

	    @Override
	    public void displayAllStudents() {
	        System.out.println("Displaying All Students:");
	        students.stream().forEach(System.out::println);
	    }

	    @Override
	    public double calculateAverageCGPA() {
	        return students.stream().collect(Collectors.averagingDouble(StudentInfo::getCgpa));
	    }
	}



