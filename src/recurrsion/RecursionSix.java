package recurrsion;
public class RecursionSix {
public static void main(String[] args) {
	int i=1; int num=3; int sum =0;
	print(i,num,sum);
}

public static void print(int i, int num, int sum) {
	if(i>num) { 
		System.out.println(sum);
		return;
	}
	sum+=i;
	print(++i, num, sum);
}
}
