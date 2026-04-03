package level_1;
public class LargestPrimeNumInRange {
public static void main(String[]args) {
	int lowerrang=1;
	int upperrange=10;
	for(int i=upperrange;i>=lowerrang;i--) {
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
