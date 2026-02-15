import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    static final String AUTHOR = "MbalieP";
    static final String CONTRIBUTER = "Dabbler65";
    
    static void printWelcome() {
      System.out.println("Welcome at the Rock-Paper-Scissor game");
      System.out.println("======================================");
      System.out.println("Author: " + AUTHOR);
      System.out.println("Contributer: " + CONTRIBUTER);
      System.out.println();   
    }   
    
    static void printRules() {
      System.out.println("Rules:");
      System.out.println("------");
      System.out.println("Rock beats Scissor");
      System.out.println("Paper beats Rock");
      System.out.println("Scissor beats Paper");
      System.out.println();
    }
    
    public static void main(String[] args) {
        final String[] choices = {"Rock", "Paper", "Scissors"};
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        printWelcome();
        printRules();
        
      while (true) { 
      
        int userChoice = scanner.nextInt();

        if (userChoice == 3) {
           System.out.println("Thanks for playing. Good Bye.");
           return;
        }
        if (userChoice < 0 || userChoice > 3) {
            // Checking if the user's input is valid
            System.out.println("You've entered an invalid number, you lose!");
        } else {
          int computerChoice = random.nextInt(3); // Generating the computer's choice

          System.out.println("You chose: " + choices[userChoice]);
          System.out.println("The computer chose: " + choices[computerChoice]);

          if (computerChoice == userChoice) {
              System.out.println("It's a draw!");
          } else if (computerChoice == 0 && userChoice == 2 || 
                     computerChoice == 1 && userChoice == 0 || 
                     computerChoice == 2 && userChoice == 1) {
              System.out.println("Computer wins, you lose!");
          } else {
              System.out.println("You win, computer loses!");
          }
        }
      } 
   }
}
