package practice;

import java.util.Scanner;

public class TravelCharges {

	public static void main(String[] args) {
		double cost;
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter distance in kms");
		double km=s.nextDouble();
		/*
		 * if(km<=2) { cost=50; }else if(km<10) { cost=50+(km-2)*15; }else if(km<20) {
		 * cost=50+(km-2)*10; } else { double price=(50+(km-2)*10); double
		 * discount=price*0.05; cost=price-discount; }
		 * System.out.println("cost of traveling is "+ price);
		 * System.out.println("5% discount you get "+ discount);
		 * System.out.println("cost of traving is beyond discount "+cost);
		 */
		double fare=(km<=2)?50:(km<=10)?(50+(km-2)*15):(50+(8*15)+(km-10)*10);
		fare=km>20?fare*0.95:fare;
		System.out.println("total fare"+fare);
		}

}
