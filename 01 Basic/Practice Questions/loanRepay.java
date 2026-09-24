/*
* BANK LOAN REPAYMENT SYSTEM
* 
* A bank loan repayment system helps customers keep track of their monthly loan installments.

* The system follows these rules:
Loan Amount = 20,000 AED
Monthly Installment = 2000 AED
If the customer pays 6 consecutive installments on time, they receive a 1000 AED bonus
added to the loan payment.
If the customer misses any installment, the bonus is not applied.

* The system needs to calculate the remaining loan balance after each payment and stop the process once the entire loan amount is  fully paid. The bonus eligibility must be checked after every 6 payments.
*/

package Conditionals;
import java.util.Scanner;

public class loanRepay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int loan = 20000, count = 0;

        while(loan > 0){
            boolean pay = false;

            System.out.println("Existing loan: " + loan);
            System.out.print("Do you want to pay your installment? (0/1): ");
            pay = sc.nextInt() == 1;

            if(pay){
                loan -= 2000;
                count++;
            }
            else count = 0;

            if(count == 6){
                System.out.println("Congratulation! You got a discount.");
                loan -= 1000;
                count = 0;
            }

        }

        System.out.println("Loan fully paid.");

        sc.close();
    }
}
