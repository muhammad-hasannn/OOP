/*
* Number guessing game
*/

package Conditionals;
import java.util.Scanner;
import java.util.Random;


public class guessNum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int n = rand.nextInt(1, 51);
        int userGuess = 0, turns = 0;

        do{
            System.out.println(n);
            System.out.print("System has generated a random number between 1 to 50. Enter your guess: ");
            userGuess = sc.nextInt();
            turns++;

            if(userGuess == n) System.out.println("Congratulations! you gussed it in " + turns + ".");


        }while(userGuess != n);
        sc.close();
    }
} 