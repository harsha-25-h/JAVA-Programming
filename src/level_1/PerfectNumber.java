package level_1;

public class PerfectNumber {
public static void main(String[] args) {
	int sum=0;
	int num=6;
	for(int i=1;i<=num/2;i++) {
		if(num%i==0) {
		  sum=sum+i;
		}
	} 
if (sum==num) {
	System.out.println("Perfect");
} 
else {
	System.out.println("Not Perfect");
}
}
}