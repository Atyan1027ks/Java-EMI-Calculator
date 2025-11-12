import java.util.Scanner;

public class EMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Step 1: Input loan details
        System.out.print("Enter Loan Amount (Principal): ");
        double principal = sc.nextDouble();
        
        System.out.print("Enter Annual Interest Rate (in %): ");
        double annualRate = sc.nextDouble();
        
        System.out.print("Enter Loan Tenure (in years): ");
        int years = sc.nextInt();
        
        // Step 2: Convert annual rate to monthly rate
        double monthlyRate = annualRate / (12 * 100);
        
        // Step 3: Total number of months
        int months = years * 12;
        
        // Step 4: Calculate (1 + R)^N using a loop instead of Math.pow
        double power = 1;
        for (int i = 1; i <= months; i++) {
            power = power * (1 + monthlyRate);  // multiply (1 + R), N times
        }
        
        // Step 5: Calculate EMI using the formula
        double emi = (principal * monthlyRate * power) / (power - 1);
        
        // Step 6: Display result
        System.out.println("\n--------------------------------------");
        System.out.println("Monthly EMI: ₹" + String.format("%.2f", emi));
        System.out.println("Total Payment (EMI x Months): ₹" + String.format("%.2f", emi * months));
        System.out.println("Total Interest: ₹" + String.format("%.2f", (emi * months) - principal));
        System.out.println("--------------------------------------");
        
        sc.close();
    }
}