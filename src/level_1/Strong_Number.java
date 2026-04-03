package level_1;
public class Strong_Number {
public static void main(String[] args) {
	int num=145;
	int sum=0;
	int fact=1;
	while(num!=0) {
for(int i=1;i<=num;i++) {
	fact=fact*i;
}sum=sum+fact;
num=num/10;
} 
	if(sum==fact)
		System.out.println("fact");
	else
		System.out.println("not fact");
}
}
