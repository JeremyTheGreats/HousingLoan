
package housingloan;

import java.util.Scanner;

public class Housingloan {

    
    public static void main(String[] args) {
       
        Scanner in = new Scanner(System.in);
        String status;
        
        System.out.print("Enter Credit Score : ");
        int score = in.nextInt();
        
        System.out.print("Enter Gross Income : ");
        float income = in.nextFloat();
        
        System.out.print("Enter House % Load price : ");
        float price = in.nextFloat();
        
        System.out.print("Enter Down Payment : ");
        float down = in.nextFloat();
        
        System.out.print("Enter Exiting Debt : ");
        float debt = in.nextFloat();
        
        float balance_to_pay = price - down;
        float monthly = balance_to_pay / 60;
        
        if ( score >= 700 ){
            
            if ( income >= 800000 ){
                
                if ( debt <= income * 0.4 ){
                    
                    if ( down >= price * 0.25 ){
                        
                        status = "Aproved";
                    }
                    else{
                        status = "Rejected ( DownPayment is too low! )";
                    }
                }
                else{
                    status = "Rejected ( Existing Debt too High! )";
                }
            }
            else{
                status = "Rejected ( Income is too low! )";
            }
        }
        else{
            status = "Rejected ( Credit is too low! )";
        }
        
        System.out.println("\n------------------------------------------------");
        System.out.println("HOUSING LOAN STATUS");
        System.out.println("------------------------------------------------");
        
        System.out.println("Credit Score       : " + score );
        System.out.printf("Gross Income       : ₱%.2f", income );
        System.out.printf("\nHouse & Lot Price  : ₱%.2f", price );
        System.out.printf("\nDown Payment       : ₱%.2f", down );
        System.out.printf("\nExisting Debt      : ₱%.2f", debt );
        System.out.printf("\nMonthly Payment    : ₱%.2f\n", + monthly );
        System.out.println("Loan Status        : " + status );
        
    }
    
}
