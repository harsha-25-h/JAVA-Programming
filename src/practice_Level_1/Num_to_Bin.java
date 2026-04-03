package practice_Level_1;

public class Num_to_Bin {
public static void main(String[] args) {
	int num=9;
	int bin=0;
	int i=1;
	while(num!=0) {
	int rem=num%2;
   bin=bin+i*rem;
   i=i*10;
   num=num/2;
   }
   System.out.println(bin);
}
}
