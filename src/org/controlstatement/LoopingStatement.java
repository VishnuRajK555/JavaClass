package org.controlstatement;

public class LoopingStatement {

	public static void main(String[] args) {
		
		for(int i=0; i<5; i++) {
			System.out.println("i: " +i);
		}
		
		System.out.println("=======================");
		
		for(int j=0; j<3; j++) {
			for(int k=0; k<5; k++) {
				System.out.println("k: " +k);
			}
			System.out.println("j: " +j);
			System.out.println("=======================");
		}
		
		int l=0;
		
		while (l>6) {
			System.out.println("l: " +l);
			
		l++;
		}
		
		System.out.println("=======================");
		
		int m=0;
		
		do {
			System.out.println("m: " +m);
		m++;	
		} while (m>7);
		
		System.out.println("=======================");
		
		}
	}


