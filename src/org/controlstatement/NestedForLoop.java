package org.controlstatement;

public class NestedForLoop {

	public static void main(String[] args) {
		
		for(int i=0; i<4; i++) {
			for(int j=0; j<2; j++) {
				System.out.println("j: " +j);
			}
			System.out.println("i: " +i);
			System.out.println("=======================");
		}

	}

}

// 1	2		3	4		5	6				7	8	
// 0	0<4		0	0<2		0	1	
// 				1	1<2		1	2
//				2	2<2	inner loop terminated	0	1
// 1	1<4		0	0<2		0	1	
//				1	1<2		1	2
//				2	2<2	inner loop terminated	1	2
// 2	2<4		0	0<2		0	1	
// 				1	1<2		1	2
// 				2	2<2	inner loop terminated	2	3
// 3	3<4		0	0<2		0	1	
//				1	1<2		1	2
//				2	2<2	inner loop terminated	3	4
// 4	4<4    Outer loop terminated