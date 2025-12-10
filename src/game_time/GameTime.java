package game_time;

import java.util.Locale;
import java.util.Scanner;

public class GameTime {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		int duration;
		if (start < end) {
			duration = end - start;
		}
		else {
			duration = 24 - start + end;
		}
		
		
		System.out.printf("The game lasted %d hours", duration);

		sc.close();
	}

}
