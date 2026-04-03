package stringProgramms;

public class StringTwentyNine {
public static void main(String[] args) {
	StringBuffer sb1 = new StringBuffer("java");
	StringBuffer sb2 = new StringBuffer("java");
	System.out.println(sb1==sb2);
	System.out.println(sb1.equals(sb2));
	String s1=new String(sb1);
	String s2=new String(sb2);
	System.out.println(s1.equals(s2));
	String s="abcde";
	System.out.println(s);
	StringBuffer sb=new StringBuffer(s);
	System.out.println(sb.reverse());
	StringBuffer res=sb.reverse();
	System.out.println(res);
}
}
