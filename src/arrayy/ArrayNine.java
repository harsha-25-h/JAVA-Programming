package arrayy;

public class ArrayNine {
	public static void main(String[] args) {
		int[]arr= {1,7,2,3,1,2,4};
		int largest=arr[0];
		int seclargest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(largest<arr[i]) {
				seclargest=largest;
				largest=arr[i];
			} if (seclargest<arr[i]||largest==seclargest) {
				if(largest!=arr[i]) {
					seclargest=arr[i];
				}
			}
		}System.out.println(largest);
		System.out.println(seclargest);
	}
}
