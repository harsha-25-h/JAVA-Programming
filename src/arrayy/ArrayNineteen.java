package arrayy;
public class ArrayNineteen {
public static void main(String[] args) {
	String s="This Is Me";
	System.out.println(s);
	String [] arr = s.split(" ");
	String result="";
	for(int i=0;i<arr.length;i++) {
		if(i==arr.length-1) result+=rev(arr[i]);
		else result+=rev(arr[i])+" ";
	}System.out.println(result);
}
public static String rev(String str) {
	String res="";
	for(int i=str.length()-1;i>=0;i--) {
		res+=str.charAt(i);
	}
	return res;
}
}
