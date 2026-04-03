package practice_Level_1;
public class LargestPrimeNumberInRange {
public static void main(String[] args) {
	int lowerrange=1;
	int upperrange=10;
	for(int i=upperrange;i>=lowerrange;i--) {
		int count=0;
		for(int j=1;j<=i;j++) {
			if(i%j==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println(i);
			break;
		}
	  }
	}
}
