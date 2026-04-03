package alphabetPattrens;

public class ThirdQ {
public static void main(String[] args) {
	int num=3;
	char ch='A';
	for (int i = 1; i < 2*num; i++) {
		for (int j = 1; j < 2*num; j++) {
			if(i+j>num&&j-i<num&&i-j<num&&i+j<num*3)
			System.out.print(ch++ +" ");
			else
				System.out.print("  ");
		}
		System.out.println();
	}
}
}
