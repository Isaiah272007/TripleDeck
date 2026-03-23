package tripledeck;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		 Scanner input = new Scanner(System.in);

	        System.out.println("Welcome to Triple Deck");
	        System.out.println("1. Start Game");
	        System.out.println("2. Exit");

	        System.out.print("Enter choice: ");
	        int choice = input.nextInt();

	        if(choice == 1) {
	            System.out.println("Game starting...");
	        } else {
	            System.out.println("Program exiting...");
	        }
	    }
	}
