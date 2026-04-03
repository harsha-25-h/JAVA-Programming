package level_1;

public class PrimeNumberMethod {
	public static void main(String[] args) {
		int num=5;
		if(prime(num)) {
			System.out.println("prime");
		}
		else {
			System.out.println("not a prime");
		}
	}
public static boolean prime(int num) {
	int count=0;
	for(int i=1;i<=num;i++) {
		if(num%i==0) count++;
	}
	return count==2;
}
}
