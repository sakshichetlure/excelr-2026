package myfirstjavaproject;
import java.util.Scanner;

public class IfConditionDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your percentage");
		
		double percentage=sc.nextDouble();  //percentage=56.7
		
		if(percentage>=40.0)  //write if variable name
		{                      //read is variable value is 56.7>40.0  true
			System.out.println("pass");
		}
		else               //skipped
		{
			System.out.println("fail");
		}
            System.out.println("Thank you");   //display"thankyou
	}

}
