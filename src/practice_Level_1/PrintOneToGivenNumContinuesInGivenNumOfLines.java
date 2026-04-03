package practice_Level_1;

public class PrintOneToGivenNumContinuesInGivenNumOfLines {
public static void main(String[] args) {
	int num=5;
	for (int i = 1; i <= num; i++) {
		for (int j = 1; j <= num; j++) {
			System.out.print(i+" ");
		}
		System.out.println();
	}
}
}
