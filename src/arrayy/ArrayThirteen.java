package arrayy;

public class ArrayThirteen {
public static void main(String[] args) {
	String str="QSpiders to Welcome";
	System.out.println(str);
	String[]arr=str.split(" ");
	String res="";
	for(int i=arr.length-1;i>=0;i--) {
		if(i==0) res+=arr[i];
		else res+=arr[i]+" ";
	}System.out.println(res);
}
}
