package bankAccount;

public class Account {

    private int balance;

    public int getBalance(){
        return balance;
    }
    public void deposit(int amount){
        if(amount > 0) {
            balance += amount;
        }
    }
    public void withdraw(int amount){
        if(amount <= balance){
            balance -= amount;
        }
    }
    public void transfer(int amount){
        if(amount <= balance){
            balance-= amount;
        }
    }

}
