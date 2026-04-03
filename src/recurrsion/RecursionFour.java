package recurrsion;
public class RecursionFour {
	public static void main(String[] args) {
		print(1,3);
	}

	public static void print(int i, int num) {
		if(i>num) return;
		System.out.println(i);
		print(++i, num);
		System.out.println(i);
		print(++i, num);

	}
}
