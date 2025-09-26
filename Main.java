// Main

import java.util.ArrayList;

public class Main {

	public static void main(String[] args){

		ArrayList<String> actions = new ArrayList<>();
		actions.add("1) Start game");
		actions.add("2) Resume game");
		actions.add("3) Pause game");
		actions.add("4) End game");

		GameMenu menu = new GameMenu(actions);

		String choice = menu.promptUser();

		try {

			int intChoice = Integer.parseInt(choice);
			doAction(intChoice, actions);

			ArrayList<String> pizzaMenuActions = new ArrayList<>();
			pizzaMenuActions.add("1. Margarita");
			pizzaMenuActions.add("2. Calzone");
			pizzaMenuActions.add("3. Gorgonzola");

			GameMenu pizzaMenu = new GameMenu(pizzaMenuActions);

			choice = pizzaMenu.promptUser();

			doAction(Integer.parseInt(choice), pizzaMenuActions);
		} catch (NumberFormatException e){
			System.out.println("Fejl: du skal taste et tal, din tosse!");
		}
	}

	public static void doAction(int action, ArrayList<String> actions){

		System.out.println("Du har valgt: ");

		switch (action){
			case 1: executeChoiceOne(); break;
			case 2: executeChoiceTwo(); break;
			case 3: executeChoiceThree(); break;
			case 4: executeChoiceFour(); break;
			default: System.out.println("Der findes ikke et punkt med det nummer"); break;
		}
	}

	public static void executeChoiceOne(){
		System.out.println("Executing first choice");
	}


	public static void executeChoiceTwo(){
		System.out.println("Executing second choice");
	}

		public static void executeChoiceThree(){
		System.out.println("Executing third choice");
	}

		public static void executeChoiceFour(){
		System.out.println("Executing fourth choice");
	}





}