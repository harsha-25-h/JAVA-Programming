package practice_Level_1;
//a number is said to be a perfect number if&only if when the given number divisors summation excluding the given number should be equal to the given number 
public class Perfect_Number {
public static void main(String[] args) {
	int num=6;
	int sum=0;
	for(int i=1;i<=num/2;i++) { // we can use for(int i=1;i<=num;i++) also but it take some more millie seconds mor compared to the existing condition 
		if(num%i==0) {
			sum=sum+i;
		}
	}
	if (sum==num) {
		System.out.println(num+" : is a perfect num");
	} else {
		System.out.println(num+" : is not a perfect num");
	}
}
}
