package practice_Level_1;

public class Count_Of_Divisors {
public static void main(String[] args) {
	int num=5;
	int count=0;
	for(int i=1;i<=num;i++) {
		if(num%i==0) {
			count++;
		}
	}
	System.out.println("count of divisors : "+count);
}
}
