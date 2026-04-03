package stringProgramms;

public class StringSeventeen {
	public static void main(String[] args) {
		String s="abbcab";
		int maxfreq=0;
		char maxchar=' ';
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			int freq=0;
			for (int j = 0; j < s.length(); j++) {
				char c2=s.charAt(j);
				if(c==c2) freq++;
			}
			if(freq>maxfreq) {
				maxfreq =freq;
				maxchar=c;
			}
		}System.out.println("min-occ-char : "+maxchar);
	}
}
