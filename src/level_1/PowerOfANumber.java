package level_1;
public class PowerOfANumber {
public static void main(String[] args) {
	int num=5;
	int exp=3;
    int power=1;
	for (int i = 1; i <= exp; i++) {
		power=num*power;
	}
	System.out.println(power);
}
}
