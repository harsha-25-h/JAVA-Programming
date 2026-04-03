package twoDArrays;
//Jagged Array
public class TwoDArrayThree {
public static void main(String[] args) {
	int [][]arr=new int[3][];//column are created during run time
	arr[0]=new int[2];
	arr[1]=new int[3];
	arr[2]=new int[1];
	//Reading Default Values;
	for (int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr[i].length; j++) {
			System.out.print(arr[i][j]+" ");
		}
		System.out.println();
	}
	//"Reading Values After Assigning;
	arr[0][0]=5; arr[0][1]=3; arr[1][0]=1; arr[1][1]=2; arr[1][2]=4; arr[2][0]=7;
	for (int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr[i].length; j++) {
			System.out.print(arr[i][j]+" ");
		}
		System.out.println();
	}
}
}
