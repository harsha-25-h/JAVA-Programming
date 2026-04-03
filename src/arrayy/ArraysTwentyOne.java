package arrayy;

public class ArraysTwentyOne {
	public static void main(String[] args) {
		String str="mango apple orange mango orange";
		String [] arr=str.split(" ");
		int countofstrings=arr.length;
		String s="";
		for(int i=0;i<arr.length;i++) {
		 String s1=arr[i];
		 int freq = 0;
		 for(int j=0;j<arr.length;j++) {
			 String s2=arr[j];
			 if(s1.equals(s2)) {
				 freq++;
				 }
			 
		 }if(freq<countofstrings) {
			 countofstrings=freq;
			 s=s1;
		 }
		} System.out.println(countofstrings);System.out.println(s);
	}
}
