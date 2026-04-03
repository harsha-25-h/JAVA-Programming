package recurrsion;
public class RecursionTen {
public static void main(String[] args) {
	String s="java";
	int index=s.length()-1;
	PrintReverse(s, index);
}
public static void PrintReverse(String str,int i) {
	if(i==-1) return;
	System.out.println(str.charAt(i));
	PrintReverse(str,--i);
}
}