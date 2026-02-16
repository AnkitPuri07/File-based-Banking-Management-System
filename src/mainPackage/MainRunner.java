package mainPackage;

import java.io.IOException;
import java.util.Scanner;

public class MainRunner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean isContinue = true;

        BankServices service = new BankServices(sc);
        while (isContinue) {
            System.out.println("<--------------------------------------->");
            System.out.println("Banking Management System");
            System.out.println("<--------------------------------------->");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Money");
            System.out.println("5. Exit");
            System.out.println("<-------------------------------------->");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                   service.createAccount();
                    break;
                case 2:
                    service.deposit();
                    break;
                case 3:
                    service.withdrawal();
                    break;
                case 4:
                    service.transfer();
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
