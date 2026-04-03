package arrayy;
public class ArraysSix {
public static void main(String[] args) {
	int[]arr= {7,2,3,1,4};
	int smallest=arr[0];
	for(int i=0;i<arr.length;i++) {
		if(smallest>arr[i])
			smallest=arr[i];
	}
	System.out.println(smallest);
}
}
