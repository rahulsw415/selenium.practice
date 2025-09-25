package sample_project;

public class InstanceVariable {
	
	String name;
	int salary;
	String depart;
	
	public  void m1() {
		
		String name= "rahul";
		int salary =9000;
		System.out.println("m1 "+name + "and salary is "+salary);
		
		
	}
	public  void m1(String name, int salary) {
		this.name=name;
		this.salary=salary;
		System.out.println("2nd m1 "+this.name +" and "+this.salary);
		
	}
	public  void m1(String name, int salary, String depart) {
		this.name=name;
		this.salary=salary;
		this.depart=depart;
		System.out.println("2nd m1 "+this.name +" and "+this.salary +"and the department is "+depart);
		
	}

	public static void main(String[] args) {
		
		InstanceVariable im= new InstanceVariable();
		im.m1();
		im.m1("Amit", 100);
		
		String depart = "QATesting";
		im.m1("Raj", 300, "Testing");

	}

}
