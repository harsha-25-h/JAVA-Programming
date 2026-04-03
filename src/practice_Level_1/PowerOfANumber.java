package practice_Level_1;

public class PowerOfANumber {
public static void main(String[] args) {
	int base=5;
	int exp=3;
	int power=1;
	for (int i = 1; i <= exp; i++) {
		power=power*base;
	}
	System.out.println(base +" power of "+exp+" is : "+power);
}
  }
