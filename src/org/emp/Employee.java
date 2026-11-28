package org.emp;

public class Employee {
		private void empID() {
			System.out.println("ID = 12345");

		}
		private void empName() {
			System.out.println("Name = Vishnu");

		}
		private void empDob() {
			System.out.println("Dob = 17/02/2026");

		}
		private void empPhone() {
			System.out.println("Phone = 987654321");

		}
		private void empEmail() {
			System.out.println("Email = xyz@gmail.com");

		}
		private void empAddress() {
			System.out.println("Address = Chennai");

		}
		
		public static void main(String[] args) {
			Employee e = new Employee();
			e.empID();
			e.empName();
			e.empDob();
			e.empPhone();
			e.empEmail();
			e.empAddress();
			
			
		}
}
