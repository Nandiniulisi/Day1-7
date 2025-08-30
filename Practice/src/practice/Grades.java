package practice;

import java.util.Scanner;

public class Grades {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int marks=s.nextInt();
		if(marks>=95) {
			System.out.println("Grade O");
		}else {
			if(marks>=90) {
				System.out.println("Grade A+");
			}else {
				if(marks>=80) {
					System.out.println("Grade A");
				}else {
					if(marks>=70) {
						System.out.println("Grade B");
					}else {
						if(marks>=60) {
							System.out.println("Grade C");
						}else {
							if(marks>=50) {
								System.out.println("Grade D");
							}else {
								if(marks>=40) {
									System.out.println("Grade E");
								}else {
										System.out.println("Grade F");
									}
							}
						}
					}
				}
			}
		}
	}

}
