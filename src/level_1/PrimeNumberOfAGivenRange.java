package level_1;

public class PrimeNumberOfAGivenRange {
public static void main(String[] args) {
	int lowerrange=1;
	int upperrange=10;
	for(int i=lowerrange;i<=upperrange;i++) {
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
