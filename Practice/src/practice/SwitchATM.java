package practice;

import java.util.Scanner;

public class SwitchATM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		double balance=60000;
		int pin=1234;
		System.out.println("enter yout pin");
		int enteredPin=s.nextInt();
		if(enteredPin !=pin) {
			System.out.println("incorrect pin existing");
			return;
		}
		int choice;
		do {
			System.out.println("||================================||");
			System.out.println("||======ATM MENU||======");
			System.out.println("||======1.check balance======||");
			System.out.println("||======2.Deposit======||");
			System.out.println("||======3.withdraw======||");
			System.out.println("||======4.EXIT======||");
			System.out.println("enter your choice");
			choice=s.nextInt();
			switch(choice) {
			case 1:
				System.out.println("your balance is"+balance);
				break;
			case 2:
				System.out.println("enter deposit amount:");
				double depositAmount=s.nextDouble();
				if(depositAmount%100!=0) {
					System.out.println("please Deposite multiples"+"Hunderd like[600,700]");
				}else {
					balance+=depositAmount;
					System.out.println("deposited $"+depositAmount+"amount successfully.new Balance is:"+balance);
				}
				break;
			case 3:
				System.out.println("enter withdraw amount:");
				double withdrawAmount=s.nextDouble();
				if(withdrawAmount%100!=0) {
					System.out.println("please withdraw multiples"+"Hunderd like[600,700]");
				}else {
						if(withdrawAmount<500) {
						System.out.println("please withdraw more than 500 rupes."+"minimum deposit is 500");
					}else {	
						if(withdrawAmount<balance) {
							balance-=withdrawAmount;
							System.out.println("withdraw $"+withdrawAmount+"amount successfully.new Balance is:"+balance);
						}else {
							System.out.println("insufficient funds");
							}
						}
				}
			case 4:
				System.out.println("Exiting.....thank your for using  ATM machine");
				break;
				default:
					System.out.println("invalid choice please choose a valid option(1-4");
					break;
			}
		}while(choice!=4);
		s.close();
	}

}
