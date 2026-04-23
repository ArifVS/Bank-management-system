import java.util.*;

// 🔹 Abstraction
abstract class Bank {
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
    abstract void checkBalance();
}

// 🔹 Inheritance + Encapsulation
class BankAccount extends Bank {
    private String name;
    private int accNo;
    private double balance;

    BankAccount(String name, int accNo){
        this.name = name;
        this.accNo = accNo;
        this.balance = 0;
    }

    // 🔹 Polymorphism (Overriding)
    @Override
    void deposit(double amount){
        if(amount > 0){
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    @Override
    void withdraw(double amount){
        if(amount > balance){
            System.out.println("Insufficient balance");
        } else if(amount <= 0){
            System.out.println("Invalid amount");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    @Override
    void checkBalance(){
        System.out.println("Balance: " + balance);
    }
}

// 🔹 Main class
public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        // 🔥 Polymorphism
        Bank user = new BankAccount(name, accNo);

        int choice;

        do{
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter amount: ");
                    user.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    user.withdraw(sc.nextDouble());
                    break;

                case 3:
                    user.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 4);
    }
}
