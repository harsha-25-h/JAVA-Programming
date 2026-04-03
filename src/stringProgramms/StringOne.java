package stringProgramms;

public class StringOne {
public static void main(String[] args) {
	String s1=new String("java");
	String s2=new String("sql");
	System.out.println(s1==s2);
	System.out.println(s1.equals(s2));
	String s3=new String("java");	
	System.out.println(s1==s3);
	System.out.println(s1.equals(s3));
	System.out.println(s1);
	System.out.println(s2);
	System.out.println(s3);
}
}
