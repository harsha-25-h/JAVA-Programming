package twoDArrays;
public class TwoDArrayOne {
public static void main(String[] args) {
	int [][] arr= new int [3][3];
	System.out.println(arr);//2D Array Add
	System.out.println(arr[0]);//1D Array Add
	System.out.println(arr[1]);//1D Array Add
	System.out.println(arr[2]);//1D Array Add
	//col length
	System.out.println(arr[0].length);//3 
	System.out.println(arr[1].length);//3 
	System.out.println(arr[2].length);//3
	//featching default values
	System.out.println(arr[0][1]);//0 
	System.out.println(arr[1][2]);//0 
	System.out.println(arr[2][0]);//0
	//Initalizing values
	arr[0][1]=5; arr[1][2]=7; arr[2][0]=3;
	//reading values
	for (int i = 0; i < arr.length; i++) 
	{      //rows==cols
		for (int j = 0; j < arr.length; j++) {
			System.out.print(arr[i][j]+" ");
		}
		System.out.println();
	}
}
}
