package org.polymorphism;

public class SBI extends HDFC{
	
	@Override
	public void getInterestRate() {
		System.out.println("SBI Interest Rate: 6.5%");
		super.getInterestRate();
	}
	
	public static void main(String[] args) {
		
		SBI s = new SBI();
		s.getInterestRate();

	}

}
