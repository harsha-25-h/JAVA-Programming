package level_1;
public class CountOfDiv {
public static void main(String[] args) {
	int count=0;
	int num=5;
	for(int i=1;i<=num;i++) {
		if(num%i==0) {
			count++;
		}	
	}	
	System.out.println("Count Of Div :"+count);
}
}
