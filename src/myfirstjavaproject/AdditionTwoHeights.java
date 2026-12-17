package myfirstjavaproject;
import java.util.Scanner;
public class AdditionTwoHeights {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("please enter height of person 1");
		double height1=sc.nextDouble();
		System.out.println("please enter height of person 2");
		double height2=sc.nextDouble();
		
		double sumheight=height1+height2;
		System.out.println("the sum of heights is"+sumheight);
		
		// TODO Auto-generated method stub

	}

}
//