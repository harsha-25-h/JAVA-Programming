package arrayy;
public class ArraySixteen {
public static void main(String[] args) {
	int [] arr= {1,2,1,3,1,2,1};
	int maxfreq=0;
	int num=1;
	for (int i = 0; i < arr.length; i++) {
		int num1=arr[i];
		int freq=0;
		for (int j = 0; j < arr.length; j++) {
			int num2=arr[j];
			if(num1==num2) freq++;
		}if(freq>maxfreq) {
			maxfreq=freq;
			num=num1;
		}
	}System.out.println("max occ num : "+num);
}
}
