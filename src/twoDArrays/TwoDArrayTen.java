package twoDArrays;

public class TwoDArrayTen {
	public static void main(String[] args) {
		int[][]a= {{1,2,3},{3,1,2},{2,1,3}};
		int[][]b= {{2,4,1},{3,2,4},{4,1,2}};
		int[][]res=new int[a.length][b.length];
		for (int i = 0; i < res.length; i++) {
			for (int j = 0; j < res.length; j++) {
				for(int k = 0; k < res.length; k++) {
				res[i][j]=res[i][j]+a[i][k]*b[k][j];
			}
				System.out.print(res[i][j]+" ");
		}
			System.out.println();
	  }
	}
}
