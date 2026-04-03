package arrayy;
public class ArraysFourteen {
public static void main(String[] args) {
	int[]arr= {2,1,3,1,2,1};
	for (int i = 0; i < arr.length; i++) {
		int num=arr[i];
		int freq=0;
		for (int j = 0; j < arr.length; j++) {
			int num2=arr[j];
			if(num==num2) freq++;
		}System.out.println(num+" freq is "+freq);
	}
}
}
