package twoDArrays;
public class TowDArrayEight {
public static void main(String[] args) {
	int[][]arr= {{1,2,3},{4,5,6},{7,8,9}};
	int[][]res=new int [arr.length][arr.length];
	System.out.println("Array arr");
	for (int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr.length; j++) {
		     System.out.print(arr[i][j]+" ");
			}
		System.out.println();
		}
	for (int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr.length; j++) {
		     res[j][i]=arr[i][j];
			}
		}
	System.out.println("Array arr After Transpose");
	for (int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr.length; j++) {
		     System.out.print(res[i][j]+" ");
			}
		System.out.println();
		}
}
}
