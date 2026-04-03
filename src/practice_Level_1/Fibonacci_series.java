package practice_Level_1;
import java.util.Scanner;
public class Fibonacci_series {
public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.println("enter the number");
	int num=scan.nextInt();
	int a=0;
	int b=1;
	for(int i=1;i<=num;i++) {
		System.out.print(a+" "); //we used print instead of println to print the output in one line instead of line by line
		int c=a+b;
		a=b;
		b=c;
	}
	scan.close();
}
}
