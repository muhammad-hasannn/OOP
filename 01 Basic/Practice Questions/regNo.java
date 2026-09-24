/*
 * Student registration number generator
 * Take first char from name convert that into ASCII code and append last two digits of ID
 */

package Conditionals;
import java.util.Scanner;


public class regNo {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name;
        int id = 0;

        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.print("Enter your ID: ");
        id = sc.nextInt();

        // converting ID into String
        String strId = new String(Integer.toString(id));

        
        // making registration number
        String regNo = "" + (int)name.charAt(0) + strId.charAt(strId.length()-2) + strId.charAt(strId.length()-1);
        
        System.out.println(regNo);
       
        sc.close();
    }
}