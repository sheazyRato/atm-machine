public class AtmOperationImpl implements AtmOperationInterf {
    private Account account;

    public AtmOperationImpl(Account account) {
        this.account = account;
    }

    @Override
    public void viewBalance() {
        System.out.println("Available Balance: " + account.getBalance());
    }

    @Override
    public void withdrawAmount(double amount) {
        if (account.withdraw(amount)) {
            System.out.println("Please collect your cash: " + amount);
            System.out.println("Updated Balance: " + account.getBalance());
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    @Override
    public void depositAmount(double amount) {
        account.deposit(amount);
        System.out.println("Amount Deposited: " + amount);
        System.out.println("Updated Balance: " + account.getBalance());
    }

    @Override
    public void viewMiniStatement() {
        System.out.println();
        System.out.println("Mini Statement:");
        for (String txn : account.getTransactions()) {
            System.out.println(txn);
        }
    }
}
