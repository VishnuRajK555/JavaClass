package org.inheritance;

public class Student extends Person {
	
	int marks = 85;
		
	private void mark() {
		System.out.println("Marks: " + marks);

	}
		
		public static void main(String[] args) {
			
			Student s = new Student();
			
			s.details();
			s.mark();
			
			
			
		}
}
