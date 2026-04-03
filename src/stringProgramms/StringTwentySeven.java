package stringProgramms;

public class StringTwentySeven {
public static void main(String[] args) {
	String s="Programer";
	System.out.println(s.indexOf('r'));
	System.out.println(s.indexOf('z'));
	System.out.println(s.indexOf('r', 3));
	System.out.println(s.lastIndexOf('r'));
	String s1="abbacabac";
	System.out.println(s1.indexOf("bac"));
	System.out.println(s1.indexOf("bac", 4));
	System.out.println(s1.lastIndexOf("ac"));
	System.out.println(s1.lastIndexOf("a", 6));
	String s2="RajaRani";
	System.out.println(s2.substring(4));
	System.out.println(s2.substring(0, 4));
	String s3="abc";
	String s4="Abc";
	System.out.println(s3.equals(s4));
	System.out.println(s3.equalsIgnoreCase(s4));
}
}
