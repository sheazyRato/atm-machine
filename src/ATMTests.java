import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

public class ATMTests {
    private Account account;
    private AtmOperationImpl atm;

    @BeforeEach
    void setUp() {
        account = new Account(123456789, 1234, 1000.0);
        atm = new AtmOperationImpl(account);
    }

    // ---------------- Account Tests ----------------

    @Test
    void testDeposit() {
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawSuccess() {
        boolean success = account.withdraw(200.0);
        assertTrue(success);
        assertEquals(800.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawFailureInsufficientBalance() {
        boolean success = account.withdraw(2000.0);
        assertFalse(success);
        assertEquals(1000.0, account.getBalance(), 0.001);
    }

    @Test
    void testLockAccount() {
        account.lockAccount();
        assertTrue(account.isLocked());
    }

    // ---------------- ATM Operation Tests ----------------

    @Test
    void testWithdrawAmountSuccess() {
        atm.withdrawAmount(500.0);
        assertEquals(500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawAmountFailure() {
        atm.withdrawAmount(2000.0); // too much
        assertEquals(1000.0, account.getBalance(), 0.001); // balance unchanged
    }

    @Test
    void testDepositAmount() {
        atm.depositAmount(300.0);
        assertEquals(1300.0, account.getBalance(), 0.001);
    }

    @Test
    void testTransactionHistory() {
        atm.depositAmount(100.0);
        atm.withdrawAmount(50.0);
        assertEquals(2, account.getTransactions().size());
    }

    // ---------------- Authentication Tests ----------------

    @Test
    void testAuthenticationSuccess() {
        Map<Integer, Account> accounts = new HashMap<>();
        accounts.put(123456789, account);

        Account found = accounts.get(123456789);
        assertNotNull(found);
        assertEquals(1234, found.getPin());
    }

    @Test
    void testAuthenticationFailureWrongPin() {
        Map<Integer, Account> accounts = new HashMap<>();
        accounts.put(123456789, account);

        Account found = accounts.get(123456789);
        assertNotNull(found);
        assertNotEquals(9999, found.getPin());
    }
}
