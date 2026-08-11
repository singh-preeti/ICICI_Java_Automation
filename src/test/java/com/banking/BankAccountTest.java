package com.banking;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class BankAccountTest {

    // ============================================================
    // DEPOSIT TEST CASES
    // ============================================================

    /*
     * Test 1: Verify that a valid deposit increases the balance.
     *
     * Arrange:
     *      Create account with initial balance of 1000
     *
     * Act:
     *      Deposit 500
     *
     * Assert:
     *      Expected balance = 1500
     */
    @Test
   public  void testDepositValidAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.deposit(500.00);

        // ASSERT
        double expected = 1500.00;
        double actual = account.showBalance();
        double delta = 0.001;

        //assertEquals(1500,account.showBalance(),0.001)
        assertEquals(expected, actual, delta);
        
    }


    /*
     * Test 2: Verify that a decimal deposit works correctly.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Deposit 250.50
     *
     * Assert:
     *      Expected balance = 1250.50
     */
    @Test
   public void testDepositDecimalAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.deposit(250.50);

        // ASSERT
        double expected = 1250.50;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 3: Verify that depositing zero does not change
     * the account balance.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Deposit 0
     *
     * Assert:
     *      Balance should remain 1000
     */
    @Test
   public void testDepositZeroAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.deposit(0.0);

        // ASSERT
        double expected = 1000.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 4: Verify that a negative deposit does not change
     * the account balance.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Deposit -500
     *
     * Assert:
     *      Balance should remain 1000
     */
    @Test
   public void testDepositNegativeAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.deposit(-500.00);

        // ASSERT
        double expected = 1000.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    // ============================================================
    // WITHDRAW TEST CASES
    // ============================================================

    /*
     * Test 5: Verify that a valid withdrawal decreases
     * the account balance.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Withdraw 300
     *
     * Assert:
     *      Expected balance = 700
     */
    @Test
    public void testWithdrawValidAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.withdraw(300.00);

        // ASSERT
        double expected = 700.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 6: Verify that a decimal withdrawal works correctly.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Withdraw 250.50
     *
     * Assert:
     *      Expected balance = 749.50
     */
    @Test
   public void testWithdrawDecimalAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.withdraw(250.50);

        // ASSERT
        double expected = 749.50;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 7: Verify that the complete balance can be withdrawn.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Withdraw 1000
     *
     * Assert:
     *      Expected balance = 0
     */
    @Test
  public  void testWithdrawEntireBalance() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.withdraw(1000.00);

        // ASSERT
        double expected = 0.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 8: Verify that withdrawing zero does not change
     * the account balance.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Withdraw 0
     *
     * Assert:
     *      Balance should remain 1000
     */
    @Test
   public  void testWithdrawZeroAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.withdraw(0.00);

        // ASSERT
        double expected = 1000.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 9: Verify that a negative withdrawal does not
     * change the account balance.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Withdraw -200
     *
     * Assert:
     *      Balance should remain 1000
     */
    @Test
    public void testWithdrawNegativeAmount() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.withdraw(-200.00);

        // ASSERT
        double expected = 1000.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 10: Verify that withdrawing more money than the
     * available balance is not allowed.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Try to withdraw 1500
     *
     * Assert:
     *      Balance should remain 1000
     */
    @Test
    public void testWithdrawMoreThanBalance() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.withdraw(1500.00);

        // ASSERT
        double expected = 1000.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    // ============================================================
    // SHOW BALANCE TEST CASES
    // ============================================================

    /*
     * Test 11: Verify the initial account balance.
     *
     * Arrange:
     *      Create account with 5000
     *
     * Act:
     *      Call showBalance()
     *
     * Assert:
     *      Expected balance = 5000
     */
    @Test
   public  void testInitialBalance() {

        // ARRANGE
        BankAccount account = new BankAccount(5000.00);

        // ACT
        double actual = account.showBalance();

        // ASSERT
        double expected = 5000.00;
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 12: Verify balance after both deposit and withdrawal.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Deposit 500
     *      Withdraw 200
     *
     * Assert:
     *      Expected balance = 1300
     */
    @Test
    public void testBalanceAfterDepositAndWithdraw() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.deposit(500.00);
        account.withdraw(200.00);

        // ASSERT
        double expected = 1300.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }


    /*
     * Test 13: Verify balance after multiple deposits
     * and multiple withdrawals.
     *
     * Arrange:
     *      Initial balance = 1000
     *
     * Act:
     *      Deposit 500
     *      Deposit 250
     *      Withdraw 300
     *      Withdraw 100
     *
     * Calculation:
     *      1000 + 500 + 250 - 300 - 100
     *      = 1350
     *
     * Assert:
     *      Expected balance = 1350
     */
    @Test
    public void testMultipleDepositsAndWithdrawals() {

        // ARRANGE
        BankAccount account = new BankAccount(1000.00);

        // ACT
        account.deposit(500.00);
        account.deposit(250.00);
        account.withdraw(300.00);
        account.withdraw(100.00);

        // ASSERT
        double expected = 1350.00;
        double actual = account.showBalance();
        double delta = 0.001;

        assertEquals(expected, actual, delta);
    }
}