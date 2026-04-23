//Bank management System
import java.util.*;
class BankAccount{
    private String name;
    private int accNo;
    private double balance;
    
    BankAccount(String name, int accNo){
        this.name = name;
        this.accNo = accNo;
        this.balance = 0;
        
    }
    void deposite(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposited:"+amount);
        }else{
            System.out.print("Invalid amount");
        }
    }
    void withdraw(double amount){
        if(amount > balance){
            System.out.print("Insufficient balance");
        }else if(amount<=0){
            System.out.print("Invalid Amount");
        }else{
            balance = balance-amount;
            System.out.print("withdrawn:"+amount);
        }
    }
    void checkBalance(){
        System.out.println("Balance:"+balance);
    }

}

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name:");
        String name = sc.nextLine();
        System.out.println("Enter account number:");
        int accNo = sc.nextInt();
        BankAccount user = new BankAccount(name,accNo);
        int choice;
        do{
            System.out.println("1. Deposit");
            System.out.println("2. withdraw");
            System.out.println("3. check Balance");
            System.out.println("4. Exit");
            
            System.out.println("Enter choice:");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter amount to Deposit:");
                    double d = sc.nextDouble();
                    user.deposite(d);
                    break;
                case 2:
                    System.out.println("Enter amount to withdraw:");
                    double w = sc.nextDouble();
                    user.withdraw(w);
                    break;
                case 3:
                    user.checkBalance();
                    break;
                case 4:
                    System.out.print("Thank you");
                    break;
                default:
                    System.out.println("Invalid choice");
                    
                    
            }
        }while(choice!=4);
    }
}
