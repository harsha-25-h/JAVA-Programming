package recurrsion;

public class RecursionTwo {
	public static void main(String[] args) {
		print(1,3);
	}

	public static void print(int i, int num) {
		System.out.println(i);
		if(i>num) return;
		System.out.println(i);
		print(++i, num);
	}
}
