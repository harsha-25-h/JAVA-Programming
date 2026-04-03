package level_1;

public class NUm_To_Bin {
public static void main(String[] args) {
	int num=9;
	int bin=0;
	int i=1;
	while(num!=0) {
		int rem=num%2;
		bin=bin+i*rem;
		i=i*10;
		num=num/2;
	}System.out.println("Bin :"+bin);
}
}
