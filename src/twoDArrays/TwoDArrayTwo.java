package twoDArrays;
import java.util.Scanner;
public class TwoDArrayTwo {
	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter Number Of Rows");
		int row=scan.nextInt();
		System.out.println("Enter Number Of cols");
		int cols=scan.nextInt();
		int [][] arr= new int [row][cols];
//		System.out.println(arr);//2D Array Add
//		System.out.println(arr[0]);//1D Array Add
//		System.out.println(arr[1]);//1D Array Add
//		System.out.println(arr[2]);//1D Array Add
//		//col length
//		System.out.println(arr[0].length);//3 
//		System.out.println(arr[1].length);//3 
//		System.out.println(arr[2].length);//3
//		//featching default values
//		System.out.println(arr[0][1]);//0 
//		System.out.println(arr[1][2]);//0 
//		System.out.println(arr[2][0]);//0
		//Initalizing values
//		arr[0][1]=5; arr[1][2]=7; arr[2][0]=3;
		//reading defeault values
		for (int i = 0; i < arr.length; i++) 
		{      //rows!=cols
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Enter elements");
		//initializing values
		for (int i = 0; i < arr.length; i++) 
		{      //rows!=cols
			for (int j = 0; j < arr[i].length; j++) {
			   arr[i][j] = scan.nextInt();
			}
			System.out.println();
		}
		//reading values after initalizing
		for (int i = 0; i < arr.length; i++) 
		{      //rows!=cols
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		scan.close();
	}
}
