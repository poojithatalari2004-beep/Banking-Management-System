package startProject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // INPUT SECTION
        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        sc.nextLine(); // clear buffer (VERY IMPORTANT)

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount user = new BankAccount(accNo, name, balance);

        // MENU LOOP
        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Details");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    user.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double wd = sc.nextDouble();
                    user.withdraw(wd);
                    break;

                case 3:
                    user.display();
                    break;

                case 4:
                    System.out.println("🙏 Thank you for using Bank System!");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠ Invalid choice!");
            }
        }
    }
}