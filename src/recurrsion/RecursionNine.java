package recurrsion;
public class RecursionNine {
public static void main(String[] args) {
	String s = "java";
	int index=0;
	print(s,index);
}

public static void print(String s, int index) {
	if(s.length()==index) return;
	System.out.println(s.charAt(index));
	print(s, ++index);
}

}
