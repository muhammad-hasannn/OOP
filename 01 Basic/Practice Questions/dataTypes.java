/*travel agency system */

package Conditionals;
import java.util.Scanner;

public class dataTypes {
    
    public static void main(String[] args) {
        String name;
        int ppn = 0, cnic = 0;
        float tp = 0.00F;
        boolean isSenior = false, isFamily = false;

        Scanner sc = new Scanner(System.in);

        // taking inputs
        System.out.println();
        System.out.print("Enter your CNIC number: ");
        cnic = sc.nextInt();
        sc.nextLine(); // clearing buffer
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.print("Enter your passport number: ");
        ppn = sc.nextInt();
        System.out.print("Enter your ticket price: ");
        tp = sc.nextFloat();
        System.out.print("Are you a senior citizen? (true/false): ");
        isSenior = sc.nextBoolean();
        System.out.print("Are you with your family? (true/false): ");
        isFamily = sc.nextBoolean();

        // displaying ticket price on the basis of input
        if(isSenior && isFamily){
            System.out.println("Your discounted ticket price is: " + (tp*0.7));
        }
        else if(isSenior){
            System.out.println("Your discounted ticket price is: " + (tp*0.8));
        }
        else if(isFamily){
            System.out.println("Your discounted ticket price is: " + (tp*0.9));
        }
        else{
            System.out.println("Your final ticket price is: " + (tp));
        }



        // this line is just to remove warnings :)
        System.out.println(cnic + name + ppn);
        

        sc.close();
    }
}