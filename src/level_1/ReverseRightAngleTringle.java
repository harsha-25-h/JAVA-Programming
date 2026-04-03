package level_1;
public class ReverseRightAngleTringle {
public static void main(String[] args) {
	int num=5;
	for(int i=1;i<=num;i++) {
		for(int j=1;j<=num;j++) {
			if(j>=i)
				System.out.print("* ");
		}
		System.out.println();
	}
}
}
