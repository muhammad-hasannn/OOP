/*
 * Create a banking system
 */

package Methods;

import java.util.Scanner;

public class Bank {
    Scanner sc = new Scanner(System.in); // as this is non-static (instance variable) so it will not be accessable in static fn

    private static float tAmount = 0.0F; // static variable, same for all objects of this class (bank)

    public void deposit() {

        System.out.print("Enter anount to deposit: ");
        float amount = sc.nextFloat();

        tAmount += amount;
        System.out.println("Amount added.");

    }

    public void widthDraw() {
        
        System.out.print("Enter amount to widthdraw: ");
        float amount = sc.nextFloat();

        if (amount > tAmount) {
            System.out.println("Insufficient balance.");
        } else {
            tAmount -= amount;
            System.out.println("Amount withdrawed successfully.");
        }

    }

    public void checkBal() {
        System.out.println("Current balance: " + tAmount);
    }

    public static void main(String[] args) {
        Bank b = new Bank();
        int choice = 0;

        do {
            System.out.println();
            System.out.println("---MENU---");

            System.out.println("1. Deposit amount.");
            System.out.println("2. Widthdraw amount.");
            System.out.println("3. Check balance.");
            System.out.println("4. Exit.");
            System.out.print("Enter choice: ");
            choice = b.sc.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    b.deposit();
                    break;
                case 2:
                    b.widthDraw();
                    break;
                case 3:
                    b.checkBal();
                    break;
                case 4:
                    System.out.println("Terminating program.");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } while (choice != 4);

        b.sc.close();
    }
}
