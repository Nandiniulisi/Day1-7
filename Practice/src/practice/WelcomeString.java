package practice;

import java.util.Scanner;

public class WelcomeString {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String city=s.next();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("hello hyderabadii...adaab");
		}else {
			if(city.equalsIgnoreCase("bangolre")) {
				System.out.println("hello kannadiga....namaskara");
			}else {
				if(city.equalsIgnoreCase("chennai")) {
					System.out.println("hello madrasi...vanakkam...");
				}else {
					System.out.println("enter valid city name");
				}
			}
		}
	}
}
