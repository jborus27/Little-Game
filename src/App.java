import java.util.Scanner;

public class App {
    
    public static void main(String[] args) throws Exception {
        try(Scanner out = new Scanner(System.in)) {
            System.out.print("Welcome, adventurer! Please enter your first and last name: ");
            String name = out.nextLine(); 
    
            System.out.print("Please input a strength score between 1 and 20: ");
            int str = Integer.parseInt(out.nextLine());
    
            System.out.print("Please input a dexterity score between 1 and 20: ");
            int dex = Integer.parseInt(out.nextLine());
    
            System.out.print("Please input a wisdom score between 1 and 20: ");
            int wis = Integer.parseInt(out.nextLine());
    
            System.out.print("Please input a charisma score between 1 and 20: ");
            int cha = Integer.parseInt(out.nextLine());
    
            Player player1 = new Player(name, str, dex, wis, cha);

            System.out.println("---------------");
            System.out.println("Welcome, " + player1.getfirstName() + "!");
            System.out.println("---------------");
            player1.printSheet();
            System.out.println("---------------");
            System.out.println("If at any time you would like to see your player setup, type 'character sheet' in in lieu of your answer.");

            System.out.println("You are");
        }
    }
}
