package org.abstraction;

public class Bike extends Vehicle {

	

	@Override
	public void start() {
		System.out.println("Bike Started");
		super.stop();
		
	}
	public static void main(String[] args) {

		Bike b = new Bike();
		b.start();

	}
}
