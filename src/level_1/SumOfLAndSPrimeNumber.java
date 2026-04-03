package level_1;

public class SumOfLAndSPrimeNumber {
public static void main(String[] args) {
	int lowerrange=1;
	int upperrange=10;
	int h=0;
	int l=0;
	int sum=0;
	for(int i=upperrange;i>=lowerrange;i--) {
		int count=0;
		for(int j=1;j<=i;j++) {
			if(i%j==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("Higest prime number of given range is :  "+i);
			break;
		}
		h=i;
	}
	for(int i=lowerrange;i<=upperrange;i++) {
		int count=0;
		for(int j=1;j<=i;j++) {
			if(i%j==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("lowest prime number of given range is : "+i);
			break;
		}
		l=i;
	}
	System.out.println("sum of higshest and lowest prime numbers is : "+ (sum =h+l));
	System.out.println(sum);
}
}
