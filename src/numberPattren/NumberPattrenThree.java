package numberPattren;

public class NumberPattrenThree {
public static void main(String[] args) {
	int num=5;
	for (int i = 1; i <= num; i++) {
		int n=num;
		int m=i-1;
		for (int j = 1; j <= num; j++) {
			if(i<=j)
				System.out.print(n-- +" ");
			else
				System.out.print(m-- +" ");
		}
		System.out.println();
	}
}
}
