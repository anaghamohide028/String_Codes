package com.stream;

public class Employee {

		private int id;
		private String Name;
		private  double salary;
		private String dept;
		
			
		
		public Employee(int id, String name, double salary, String dept) {
			super();
			this.id = id;
			Name = name;
			this.salary = salary;
			this.dept = dept;
		}

		public int getId() {
			return id;
		}

		public String getName() {
			return Name;
		}
		
		public double getSalary() {
			return salary;
		}
		
		public String getDept() {
			return dept;
		}
		@Override
		public String toString() {
			return "Employee [id=" + id + ", Name=" + Name + ", salary=" + salary + ", dept=" + dept + "]";
		}
	
		
		

	

}
