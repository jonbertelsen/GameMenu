// GameMenu

import java.util.ArrayList;
import java.util.Scanner;

public class GameMenu{


	// Attributes

	private ArrayList<String> actions = new ArrayList<>();

	// Constructor

	public GameMenu(ArrayList<String> actions){
		this.actions = actions;
	}

	// Methods

	public String promptUser(){
		Scanner scanner = new Scanner(System.in);
		String choice = "";

		System.out.println("Type a number to choose an action > ");
		displayMenu();
		choice = scanner.nextLine();
		return choice;
	}

	public void displayMenu(){

		for (String menuItem : actions){  // for-each loop
			System.out.println(menuItem);
		}

		//for (int i = 0; i < actions.size(); i++){
		//	System.out.println(actions.get(i));
	    //}
	}



}