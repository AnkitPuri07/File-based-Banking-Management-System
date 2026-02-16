package mainPackage;

import java.util.Scanner;

public class MainRunner {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isContinue = true;
        while (isContinue) {
            System.out.println("<--------------------------------------->");
            System.out.println("Banking Management System");
            System.out.println("<--------------------------------------->");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Money");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    isContinue = false;
                    System.out.println("Thank you for using Banking Management System");
                    System.out.println("Please visit again ");
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
