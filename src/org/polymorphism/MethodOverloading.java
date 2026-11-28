package org.polymorphism;

public class MethodOverloading {

		private void add(int a, int b) {
			System.out.println("Sum of two integers: " + (a+b));
		}
		
		private void add(int a, int b, int c) {
			System.out.println("Sum of three integers: " + (a+b+c));
		}
		
		private void add(double a, double b) {
			System.out.println("Sum of two doubles: " + (a+b));
		}
		
		public static void main(String[] args) {
			
			MethodOverloading m = new MethodOverloading();
			
			m.add(10, 5);
			m.add(10, 10, 10);
			m.add(6.2, 6.3);
		}
}
