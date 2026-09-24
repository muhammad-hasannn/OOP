/* Salary Managment System */

package Conditionals;
import java.util.Scanner;

public class salManagSys {

    /*Function to calculate final salary */
    public static float getFinalSal(float basicSal, boolean tenYearExp, boolean isMarried){
        float houseAll = basicSal*0.3F, medAll = basicSal*0.1F;
        float expBonus = 0.0F, marriageBonus = 0.0F;

        // MORE SIMPLIFICATION CAN BE DONE IN RETURN STATEMENT
        
        if(tenYearExp && isMarried){
            expBonus = 500;
            marriageBonus = 200;
            return (basicSal + houseAll + medAll + expBonus + marriageBonus);
        }
        else if(tenYearExp){
            expBonus = 500;
            return (basicSal + houseAll + medAll + expBonus + marriageBonus);
        }
        else if(isMarried){
            marriageBonus = 200;
            return (basicSal + houseAll + medAll + expBonus + marriageBonus);
        }

        return (basicSal + houseAll + medAll + expBonus + marriageBonus);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        float basicSal = 0.0F;
        boolean tenYearExp = false, isMarried = false;


        for(int i = 0; i < 5; i++){
            System.out.println();
            System.out.println("Employee number: " + (i+1));

            System.out.print("\tEnter your basic salary: ");
            basicSal = sc.nextFloat();
            System.out.print("\tDo you have a more than ten year experience? (true/false): ");
            tenYearExp = sc.nextBoolean();
            System.out.print("\tAre you married? (0/1): ");
            isMarried = sc.nextInt() == 1;

            System.out.println();
            System.out.println("\tNet pay is: " + (getFinalSal(basicSal, tenYearExp, isMarried)));
        }
        sc.close();
    }
}