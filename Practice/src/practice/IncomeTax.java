package practice;

import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);	
		int income=s.nextInt();
		double tax=income<=300000?0.05*income:income<=1000000?0.10*income:0.15*income;
		tax=(income>2000000)?income*0.14:tax;
		System.out.println(tax);
	}

}
