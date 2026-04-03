package level_1;
public class Tasktow {
public static void main(String[] args) {
	int num=5;
	for (int i = 1; i <= num; i++) {
		for (int j = 1; j <= num; j++) {
			if(i+j==num+1||j==num||i==num)
				System.out.print("* ");
			else
				System.out.print("  ");
		}
		System.out.println();
	}
}
}
