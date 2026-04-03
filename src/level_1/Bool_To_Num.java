package level_1;

public class Bool_To_Num {
	public static void main(String[] args) {
		int num=1001;
		int dec=0;
		int i=1;
		while(num!=0) {
			int rem=num%2;
			dec=dec+i*rem;
			i=i*2;
			num=num/10;
		}System.out.println("Dec :"+dec);
	}
}
