package practice_Level_1;

public class Leap_Year {
public static void main(String[] args) {
	int year=1900;
	if(year%400==0||year%4==0 && year%100!=0) 
		System.out.println(year+" : is leap year");
	
	else 
		System.out.println(year+" : is not leap year");
}
}
