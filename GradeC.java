import java.util.Scanner;
class GradeC
{
	public static void main(String [] args)
	{
		int percentage,grade;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Percentage:");
		percentage= sc.nextInt();
		grade = percentage/10;
		switch(grade)
		{
			case 9:
			 System.out.println("Your grade is A.");
			 break;
			case 8:
			 System.out.println("Your grade is B.");
			 break;
			case 7:
			 System.out.println("Your grade is C.");
			 break;
			case 6:
			 System.out.println("Your grade is D.");
			 break;
			case 5:
			 System.out.println("Your grade is E.");
			 break;
			default:
			 System.out.println("Invalid input");
		}
	}
}
			 
			
	
		