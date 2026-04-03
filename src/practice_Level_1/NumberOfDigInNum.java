package practice_Level_1;

public class NumberOfDigInNum {
public static void main(String[] args) {
	int num=145;
	int count=0;
	while(num!=0) {
		num=num/10;
		count++;
	}
	System.out.println(count);
}
}
