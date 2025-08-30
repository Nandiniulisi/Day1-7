package practice;

import java.util.Scanner;

public class AtmMachine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double accountBalance=100000;
		Scanner s=new Scanner(System.in);
		double withdraw=s.nextDouble();
		if(accountBalance<=withdraw) {
			accountBalance-=withdraw;
			System.out.println("withdrawn successfully");
		}else {
			System.out.println("not having enough money in your account");
		}
	}

}
