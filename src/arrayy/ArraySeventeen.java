package arrayy;
public class ArraySeventeen {
public static void main(String[] args) {
	int[]arr= {1,2,3,4,5};
	int userinput=2;
	int [] result=new int [arr.length];
	int k=0;
	for (int l = 0; l < arr.length; l++) {
		System.out.print(arr[l]+" ");		
	}
	System.out.println();
	for(int i=userinput;i<arr.length;i++) {
        result[k++]=arr[i];
	}
	for (int j = 0; j < userinput; j++) {
        result[k++]=arr[j];		
	}
	for (int n=0;n<=result.length-1;n++) {
		System.out.print(result[n]+" ");
	}
	System.out.println();
  }
}
