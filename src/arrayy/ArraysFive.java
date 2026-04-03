package arrayy;

public class ArraysFive {
	public static void main(String[] args) {
		int [] arr= {7,2,3,1,4,5};
	    for (int i = 0; i < arr.length; i++) {
			int num=arr[i];
			int prime=1;
			if(num>1) {
				for(int j=2;j<num;j++) {
					if(num%j==0) {
						prime=0;
					}
				}if(prime==1) {
					System.out.println(num);
				}
			}
		}
	}
}
