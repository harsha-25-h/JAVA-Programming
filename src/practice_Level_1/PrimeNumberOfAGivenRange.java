package practice_Level_1;

public class PrimeNumberOfAGivenRange {
public static void main(String[] args) {
	int lowerlimit=0;
	int upperlimit=10;
	for(int i=lowerlimit;i<=upperlimit;i++) {
		int count=0;
		for(int j=1;j<=i;j++) {
			if(i%j==0) count++;
		}
		if(count==2) {
			System.out.println(i);
		}
	}
}
}
