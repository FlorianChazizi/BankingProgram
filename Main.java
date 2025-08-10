package BankingProgram;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args ) {

        // Java Banking Program 

        // Declaration 
        short input = 0;
        double balance = 0;

        // display menu
        System.out.println("Welcome to the Banking Program!");

        while( input != 4 ) {
            System.out.println("Please choose an option:");

            System.out.println("Display Balance (1).");
            System.out.println("Deposit Money (2).");
            System.out.println("Withdraw Money (3).");
            System.out.println("Exit (4).");

            input = scanner.nextShort();

            switch(input) {
                case 1:
                    balance = displayBalance(balance);
                    
                    break;
                case 2:
                    balance += deposit();
                    break;
                case 3:
                    balance -= withdraw(balance);
                    break;
                case 4:
                    System.out.println("Exit bro.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    static double displayBalance(double balance){
         System.out.println("Balance: $" + balance);   
         return balance;
     }
    static double deposit() {
        double amount = 0;
        System.out.print("Enter the amount to deposit: $");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid amount. Please enter a positive number.");
            return 0;
        }else {
            return amount;
        }
    }
    static double withdraw(double balance) {
        double amount = 0;
        
        System.out.print("Enter the amount to withdraw: $");
        amount = scanner.nextDouble();

        if ( amount > balance ) {
            System.out.println("Insufficient funds. Please enter a valid amount.");
            return 0;   
        } else if ( amount < 0 ) {
            System.out.println("Invalid amount. Please enter a positive number.");
            return 0;
        } else {
            return amount;
        }
    }

}
