package org.abstraction;

public class Sbi_Atm implements Bank{

	@Override
	public void withDrawn() {
		System.out.println("Money withdrawn from sbi atm");
		
	}

	@Override
	public void checkbalance() {
		System.out.println("Balance checked through sbi atm");
		
	}

	@Override
	public void depositMoney() {
		System.out.println("Money deposited through sbi atm");
		
	}
		public static void main(String[] args) {
			
			Sbi_Atm s = new Sbi_Atm();
			
			s.withDrawn();
			s.checkbalance();
			s.depositMoney();
		}
}
