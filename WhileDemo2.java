import java.util.Scanner;

public class WhileDemo2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.print("Enter an even number:");
			int num=sc.nextInt();
			if(num%2!=0)
			{
				System.out.println("\nPlease enter an even number\n");
				continue;
			}
			int square=num*num;
			System.out.println("\nSquare of "+num+" is "+square);
			break;
		}
	}
}
