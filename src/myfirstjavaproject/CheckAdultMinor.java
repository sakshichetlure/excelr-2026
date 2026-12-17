package myfirstjavaproject;
import java.util.Scanner;

public class CheckAdultMinor {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age");
		int age=sc.nextInt();
		if(age>=18)
		{
			System.out.println("adult");
		}
		else
		{
			System.out.println("minor");
		}
	System.out.println("Thanks");
	}

}
