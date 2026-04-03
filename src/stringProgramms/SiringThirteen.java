package stringProgramms;

public class SiringThirteen {
	public static void main(String[] args) {
		String s="programming";
	    s=s.toUpperCase();
	    int count=0;
	   for (int i = 0; i < s.length(); i++) {
		char c= s.charAt(i);
		switch(c) {
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':count++;
		}
	}System.out.println("Count Of Vowels In "+s+" is : "+count);
	}
}
