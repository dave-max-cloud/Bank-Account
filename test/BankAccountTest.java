package bankAccount;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BankAccountTest{
    @Test
    public void testThatWhenAccountIsCreatedBalanceIsZero(){
        Account account = new Account();
        assertEquals(0,account.getBalance());
    }

    @Test
    public void testThatWhenIDeposit5k_IGetBalance0f5k() {

        Account account = new Account();
        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());
    }

    @Test
    public void testThatWhenIDepositNegativeAmountAccountBalaceIsZero(){
        Account account = new Account();
        account.deposit(-5000);
        assertEquals(0, account.getBalance());

    }

    @Test
    public void testThatWhenIWithdraw2kBalanceIs3k(){
        Account account = new Account();
        account.deposit(5000);
        account.withdraw(2000);
        assertEquals(3000, account.getBalance());
    }

    @Test
    public void testThatWhenITransfer5kBalanceIs0Naira(){
        Account account = new Account();
        account.deposit(5000);
        account.transfer(5000);
        assertEquals(0, account.getBalance());
    }
}

