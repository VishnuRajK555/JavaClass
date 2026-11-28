package org.polymorphism;

public class Dog extends Animal{
	@Override
	public void makeSound() {
		System.out.println("Dog says: Bark");
		super.makeSound();
	}
	
	public static void main(String[] args) {
		
		Dog d = new Dog();
		d.makeSound();
	}
}
