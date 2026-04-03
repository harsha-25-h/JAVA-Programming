package numberPattren;

public class NUmberPattrenSix {
	public static void main(String[] args) {
		int num=3;
		for (int i = 1; i <= num ; i++) {
			int n=i;
			int m=1;
			for (int j = 1; j < 2*num; j++) {
				if(i+j>num&&j-i<num) {
					if(j<=num)
						System.out.print(n-- +" ");
					else
						System.out.print(++m +" ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
	}
}
