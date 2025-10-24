import java.util.Scanner;
class Gender
{
	public static void main(String [] args)
	{
		String gender,male,female;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your gender:");
		gender = sc.nextLine();
		switch(gender)
		{
			case "male":
			 System.out.println("Your gender is male.");
			 break;
			case "female":
			 System.out.println("Your gender is female.");
			 break;
			default:
			 System.out.println("Others.");
		}
	}
}
			