package arrayy;

public class ArrayOne {
public static void main(String[] args) {
	int [] arr= new int[5];
	System.out.println(arr);
	System.out.println("length of arr : "+arr.length);
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	//System.out.println(arr[10]); // arrayIndexOutOfBoundException
	arr[0]=7; arr[2]=5;
	System.out.println(arr[0]);
	System.out.println(arr[2]);
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
}
}
