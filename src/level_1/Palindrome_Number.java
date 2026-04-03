package level_1;

public class Palindrome_Number {
public static void main(String[] args) {
	int num=121;
	int temp=num;
	System.out.println(num);
	int rev=0;
	while(num!=0) {
		int rem=num%10;
		rev=rev*10+rem;
		num=num/10;
	}	if (temp==rev) {
		System.out.println("palindrome");
	} else {
		System.out.println("not palindrome");
	}
}
}
