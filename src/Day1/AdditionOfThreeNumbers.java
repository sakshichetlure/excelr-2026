package Day1;
import java.util.Scanner;

public class AdditionOfThreeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("please enter number 1");
		int number1=sc.nextInt();
		System.out.println("please enter number 2");
		int number2=sc.nextInt();
		System.out.println("please enter number 3");
		int number3=sc.nextInt();
		int sumNumbers=number1+number2+number3;
		System.out.println("The sum of numbers is"+sumNumbers);
		

	}

}
