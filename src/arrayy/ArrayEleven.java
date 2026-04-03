package arrayy;
public class ArrayEleven {
public static void main(String[] args) {
	String str="AEIOU";
	System.out.println(str);
	System.out.println(str.length());
	char [] ch=str.toCharArray();
	System.out.println(ch.length);
	for (int i = 0; i < ch.length; i++) {
		System.out.println(ch[i]);
	}
}
}
