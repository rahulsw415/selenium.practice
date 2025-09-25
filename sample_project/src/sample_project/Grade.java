package sample_project;

public class Grade {

	public static void main(String[] args) {
		
		grade();

	}
	
	public static void grade() {
		
		int marks=75;
		
		if(marks>=75) {
			System.out.println("A+ grade");
		}else if(marks>=60 && marks<75)
		{
			System.out.println("A grade");
		}
		else if(marks>=33 && marks<60)
		{
		System.out.println("B grade");
		}
		else {
			System.out.println("Will write later");
		}
			
		
	}

}
