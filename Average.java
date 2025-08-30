import java.math.*;
class Average{
	public static void main(String[] args){
		int test1=90;
		int test2=95;
		int test3=100;
		int sum=test1+test2+test3;
		double avg=sum/3.0;
		int average=(int)Math.ceil(avg);		
		System.out.println("average of three tests"+average);
	}
}