package recurrsion;
public class RecursionSeven {
public static void main(String[] args) {
	int num=3;
	System.out.println(sumNum(num));
}

public static int sumNum(int num) {
	if(num==1) return 1;
	return num+sumNum(--num);
}
}
