package arrayy;

public class ArrayEighteen {
	public static void main(String[] args) {
		int[]arr= {1,2,3,4,5};
		int userinput=2;
		int [] result=new int [arr.length];
		int k=0;
		for (int l = 0; l < arr.length; l++) {
			System.out.print(arr[l]+" ");		
		}
		System.out.println();
		for(int i=arr.length-userinput;i<arr.length;i++) {
	        result[k++]=arr[i];
		}
		for (int j = 0; j < arr.length-userinput; j++) {
	        result[k++]=arr[j];		
		}
		for (int n:result) {
			System.out.print(n+" ");
		}
		System.out.println();
	  }
}
