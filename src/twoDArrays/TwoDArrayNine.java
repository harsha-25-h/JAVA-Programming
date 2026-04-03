package twoDArrays;

public class TwoDArrayNine {
public static void main(String[] args) {
	int[][]a= {{1,2,3},{3,1,2},{2,1,3}};
	int[][]b= {{2,1,3},{1,5,1},{2,3,4}};
	int[][]res=new int[a.length][b.length];
	for (int i = 0; i < res.length; i++) {
		for (int j = 0; j < res.length; j++) {
			res[i][j]=a[i][j]+b[i][j];
			System.out.print(res[i][j]+" ");
		}
		System.out.println();
	}

}
}
