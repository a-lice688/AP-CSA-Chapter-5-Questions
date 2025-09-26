import java.util.Scanner;

public class GuessMyNumber {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        int randomInt = (int) (Math.random() * 100);

        System.out.print("Let's play a game! \nPlease enter: \n1 for the basic version \n2 for the advanced version \nYour choice: ");
        
        int choice = s.nextInt();
        
        if (choice != 1 && choice != 2) {
            System.out.print("Invalid. Please re-enter your choice: ");
            choice = s.nextInt();
        } 
        
        while (choice == 1 || choice == 2) {
            
            System.out.print("Please enter a number between 0 and 99; " + "\n" + "enter \"999\" if you want to quit: ");
    
            int guess = s.nextInt();
            int guessCount = 0;
    
            if (guess == 999) {
                System.out.print("Okay, bye, loser!");
                return;
            }
            
            if (guess < 0 || guess >= 100) {
                System.out.print("Please enter a valid value, dunderhead: ");
                guess = s.nextInt();
            }
            
            if (choice == 1) {
                 if (guess == randomInt) {
                    System.out.print("You guessed correctly in 1 try!");
                } else {
                    System.out.println("My number was " + randomInt);
                    System.out.print("Your guess was off by " + Math.abs(randomInt - guess) + ".");
                }
                
             } else {
                while (guess != 999) {
            
                    guessCount++;
                    if (guess > randomInt) {
                        System.out.print("Guess lower: ");
                    } else if (guess < randomInt) {
                        System.out.print("Guess higher: ");
                    } else {
                        System.out.print("You guessed correctly in " + guessCount + " tries!");
                        break;
                    }   
            
                     guess = s.nextInt(); 
         
                 }
                 
            }   
            break;
        }   
    }
}