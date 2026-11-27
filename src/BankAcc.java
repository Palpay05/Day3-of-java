public class BankAcc {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Vikas", 1000);
        account.deposit(120000);
        account.displayBalance();
    }
}

class BankAccount{
    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;}

    void deposit (double amount){
        if (amount>0){
            balance+=amount;
        }
        }

        void displayBalance(){
        System.out.println(accountHolder+":" + balance);
        }

    }

