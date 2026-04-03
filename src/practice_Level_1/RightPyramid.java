package practice_Level_1;

public class RightPyramid {
	public static void main(String[] args) {
		int num=3;
		for (int i = 1; i < 2*num; i++) {
			for (int j = 1; j <= num ; j++) {
				if(i>=j&&i+j<=num*2)
					System.out.print("* ");
				else
				System.out.print("  ");
			}
			System.out.println();
		}
	}
}
