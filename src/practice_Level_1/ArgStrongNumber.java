package practice_Level_1;

public class ArgStrongNumber {
public static void main(String[] args) {
	int num=153;
	int num2=num;
	int count=0;
			while(num!=0) {
				num=num/10;
				count++;
			}
			int exp=count;
			int sum=0;
			int num3=num2;
			while(num2!=0) {
				int base=num2%10;
				int power=1;
			for(int i=1;i<=exp;i++) {
				power=power*base;
			}
			sum=sum+power;
			num2=num2/10;
			}
			if(num3==sum) {
				System.out.println("Armstrong");
			}
			else 
			{
				System.out.println("Not Armstrong");
			}
}
}
