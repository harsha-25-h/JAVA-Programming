package numberPattren;

public class NumberProgramFour {
public static void main(String[] args) {
	int num=3;
	for (int i = 1; i <= num; i++) {
		int n=1;
		for (int j =1; j < 2*num; j++) {
			if(i+j>num&&j-i<num)
				System.out.print(n++ +" ");
			else
				System.out.print("  ");
		}System.out.println();
	}
}
}
