package recurrsion;
public class RecursionEight {
public static void main(String[] args) {
	int num=3;
	System.out.println(fact(num));
}
public static int fact(int num) {
	if(num==1||num==0) return 1;
	return num*fact(--num);
}
}
