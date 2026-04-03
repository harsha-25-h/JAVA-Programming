package stringProgramms;

public class StringSixteen {
	public static void main(String[] args) {
		String s="abbcab";
		int minfreq=s.length();
		char minchar=' ';
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			int freq=0;
			for (int j = 0; j < s.length(); j++) {
				char c2=s.charAt(j);
				if(c==c2) freq++;
			}
			if(freq<minfreq) {
				minfreq =freq;
				minchar=c;
			}
		}System.out.println("min-occ-char : "+minchar);
	}
}
