package org.polymorphism;

public class NewTaxLimit extends OldTaxLimit {
	
	@Override
	public void taxLimit(int limit) {
		System.out.println("NewTaxLimit: " + limit);
		super.taxLimit(10000);
	}
		public static void main(String[] args) {
			
			NewTaxLimit n = new NewTaxLimit();
			
			n.taxLimit(15000);
		}
}
