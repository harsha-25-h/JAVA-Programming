package recurrsion;

public class RecursionEleven {
public static void main(String[] args) {
	String s="abc";
	System.out.println(swap(s,1,2));
	}

public static String swap(String s, int i, int j) {
	if(s.length()<=1) return s;
	char [] ch=s.toCharArray();
	char temp=ch[i];
	ch [i]=ch[j];
	ch[j]=temp;
	return new String (ch);
}

}
