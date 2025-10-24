import java.util.Scanner;
class AdultC
{
	public static void main (String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if (age>=18)
		{
			System.out.println("you are an Adult.");
		}
		else
		{
			System.out.println("you are a Child.");
		}
		sc.close();
	}
}


	

