package practice;

import java.util.Scanner;

public class TernaryGrade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter marks");
		int marks=s.nextInt();
		String grade=(marks>=90)?"O":(marks>=80)?"S":(marks>=70)?"A":(marks>=60)?"B":(marks>=50)?"C":(marks>=40)?"D":"Fail";
		System.out.println("student Grade according to marks "+grade);
		s.close();

	}

}
