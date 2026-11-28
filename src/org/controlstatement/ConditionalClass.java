package org.controlstatement;

public class ConditionalClass {

	public static void main(String[] args) {
		
		int a = 171;
		int b = 161;
		int c = 157;
		
		if (a>b && a>c) {
			System.out.println("A is tallest");
		} else if (b>a && b>c) {
			System.out.println("B is tallest");
		} else {
			System.out.println("C is tallest");
		}
		
		switch ("India") {
		case "Bharath": {
			System.out.println("Bharath India");
			break;
		}	
		case "India won": {
			System.out.println("Indian");
			break;
		}
		default:
			System.out.println("Print failed");
			break;
				
		}
	}

	}
