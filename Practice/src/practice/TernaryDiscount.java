package practice;

import java.util.Scanner;

public class TernaryDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter purchase Amount:");
		double purchaseAmount=s.nextDouble();
		double discount=(purchaseAmount>100)?0.2:(purchaseAmount>=50)?0.1:0.0;
		double discountAmount=purchaseAmount-discount;
		double remainingAmount=purchaseAmount-discountAmount;
		double percentDiscount=discount*100;
		System.out.println("amount after applying"+percentDiscount+"% discount:"+remainingAmount);
		System.out.println("discount Appled"+discountAmount);
		s.close();
		
		
	}

}
