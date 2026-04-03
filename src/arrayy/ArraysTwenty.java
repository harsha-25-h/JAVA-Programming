package arrayy;

public class ArraysTwenty {
public static void main(String[] args) {
	String s="I Love My Mom And Dad";
	System.out.println(s);
	String [] arr=s.split(" ");
	for(int i=0;i<arr.length;i++) {
		if(palindrome(arr[i])) System.out.println(arr[i]);
	}
}
public static boolean palindrome(String str) {
	if(str.length()==1) return true;
	str=str.toUpperCase();
	int i=0;
	int j=str.length()-1;
	while(i<j) {
		if(str.charAt(i)!=str.charAt(j)) return false;
		 i++; j--;
	}
	return true;
}
}
