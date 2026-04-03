package arrayy;

public class ArrayFifteen {
public static void main(String[] args) {
	int [] arr= {2,1,3,1,2,1};
	int minfreq=arr.length;
	int num=1;
	for (int i = 0; i < arr.length; i++) {
		int num1=arr[i];
		int freq=0;
		for (int j = 0; j < arr.length; j++) {
			int num2=arr[j];
			if(num1==num2) freq++;
		}if(freq<minfreq) {
			minfreq=freq;
			num=num1;
		}
	}System.out.println("min occ num : "+num);
}
}
