package com.user;

import java.util.Scanner;

import com.App.Sbi;
import com.impl.Rbi;

public class Test {

    public static void main(String[] args) {
        Rbi bank = new Sbi();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== BANK MENU ======");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Balance Check");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bank.createAccount();
                    break;
                case 2:
                    bank.displayAllDetails();
                    break;
                case 3:
                    bank.depositeMoney();
                    break;
                case 4:
                    bank.withdrawal();
                    break;
                case 5:
                    bank.balanceCheck();
                    break;
                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
