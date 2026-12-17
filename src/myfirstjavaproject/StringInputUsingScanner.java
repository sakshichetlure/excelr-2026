package myfirstjavaproject;

import java.util.Scanner;

public class StringInputUsingScanner {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
		
		System.out.println("please enter your name ");
		//String name=sc.next();  //entire string
		char ch=sc.next().charAt(0);
		
		System.out.println(ch);
		

	}

}
