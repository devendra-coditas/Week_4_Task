package week4.Task.ResultAnalyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ResultAnalyzer {
	public  void display() {
		List<Student> student=new ArrayList();
		
		student.add(new Student("Devendra",70));
		student.add(new Student("Lalit",85));
		student.add(new Student("Pratiksha",92));
		student.add(new Student("Rahul",60));
		student.add(new Student("Neha",88));
		
		Optional<Student> topper= student.stream()
				.max(Comparator.comparingDouble(Student::marks));
		
		Optional<Student> lowest= student.stream()
				.min(Comparator.comparingDouble(Student::marks));
		
		System.out.println("Topper Student: "+topper);
		System.out.println("Lowest Student: "+lowest);
		
		System.out.println("First Student : "+student.getFirst());
		System.out.println("Last Student : "+student.getLast());
		
		System.out.println("Reversed List : ");
		student.reversed().forEach(System.out::println);
		
	}

}
