package arrayy;

import java.util.Scanner;

public class ArraysTwo {
public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter Size Of Array");
	int size=scan.nextInt();
	int [] arr = new int[size];
	System.out.println("Array Created,Enter Values");
	for (int i = 0; i < arr.length; i++) {
		arr[i]=scan.nextInt();
	}
	for (int i = 0; i < arr.length; i++) {
		System.out.println(arr[i]);
	}
	scan.close();
}
}
