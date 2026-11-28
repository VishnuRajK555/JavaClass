package org.polymorphism;

public class Task2 {
		private void area(int square) {
				System.out.println("Area of square: " + (square * square));
		}
		
		private void area(int length, int breadth) {
			System.out.println("Area of square: " + (length * breadth));
	}
		
		public static void main(String[] args) {
			
			Task2 t = new Task2();
			
			t.area(5);
			t.area(5, 4);
		}
}
