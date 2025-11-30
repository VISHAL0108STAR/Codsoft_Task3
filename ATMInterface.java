
import java.util.Scanner;

class UserAccount {
    int userBalance = 2000;

    public void withdraw(int ammount) {

        if (userBalance >= ammount) {
            userBalance = userBalance - ammount;
            System.out.println("\nBalance withdraw Successful..\n");
        } else {
            System.out.println("\nNot enough Balance in Account..\n");
            return;
        }

    }

    public void deposit(int ammount) {
        System.out.println("\nBalance:" + userBalance);
        userBalance += ammount;
        System.out.println("Ammount Deposit  Successfully..");
        System.out.println("Balance:" + userBalance + "\n");
    }

    public void checkBalance() {
        System.out.println("Balance:" + userBalance + "\n");

    }

}

public class ATMInterface extends UserAccount {
    Scanner sc = new Scanner(System.in);
    int withdrawammount = 0;
    int depositAmmount = 0;
    int userChoice = 0;

    public void userInterface() {
        while (true) {
            System.out.println("Select options!!");
            System.out.print("(1)Withdraw \n(2)Deposit \n(3)Balance Check  \n(4)Exit \nEnetr Your Choice:");
            userChoice = sc.nextInt();

            while (true) {
                if (userChoice == 1) {
                    System.out.println("withdraw limit:5000rs");
                    System.out.println("Enter Withdraw Ammount:");
                    withdrawammount = sc.nextInt();
                    if (withdrawammount <= 5000) {
                        withdraw(withdrawammount);
                        break;
                    } else {
                        System.out.println("\nplease Enter the Ammount between 5000rs!!\n");
                        continue;
                    }
                } else if (userChoice == 2) {
                    System.out.println("\nEnter Deposit Ammount:");
                    depositAmmount = sc.nextInt();
                    deposit(depositAmmount);
                    break;
                } else if (userChoice == 3) {
                    checkBalance();
                    break;
                } else {
                    System.out.println("\nplease Enter the Right choice");
                    break;
                }
            }
            if (userChoice == 4) {
                break;
            }
            userChoice = 0;
        }
    }

    public static void main(String[] args) {
        ATMInterface aa = new ATMInterface();
        aa.userInterface();
    }
}
