package practice_Level_1;

public class StrongNumber {
public static void main(String[] args) {
	int num=145;
	int temp=num;
	int sum=0;
	while(num!=0) {
		int rem=num%10;
		int fact=1;
	for(int i=1;i<=rem;i++) {
		fact=fact*i;
		}
	    sum=sum+fact;
		num=num/10;
	}
	if(sum==temp)
		System.out.println(temp+" : is Strong");
	else
		System.out.println("not Strong");
}
}
