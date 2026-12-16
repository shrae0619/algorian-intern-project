import java.math.BigDecimal;
import java.math.RoundingMode;

//interface
interface Transactions {
    void deposit(BigDecimal amount);
    BigDecimal withdraw(BigDecimal amount);
}

//functional interface
@FunctionalInterface
interface InterestCalculation {
    BigDecimal calculateInterest(BigDecimal balance, double interestRate);
}

//abstract class
abstract class BankAccount implements Transactions {
    private String account_no;
    private String account_holder;
    private BigDecimal account_balance;

    //constructor
    BankAccount (String account_no, String account_holder, BigDecimal account_balance) {
        if (!validateAccountNo(account_no)) {
            throw new IllegalArgumentException("Invalid account number");
        }
        if (!validateAccountHolder(account_holder)) {
            throw new IllegalArgumentException("Invalid account holder");
        }
        if (!validateAccountBalance(account_balance)) {
            throw new IllegalArgumentException("Invalid account balance");
        }
        this.account_no = account_no;
        this.account_holder = account_holder;
        this.account_balance = account_balance;
    }

    //update account balance
    protected void updateAccountBalance(BigDecimal updatedBalance) {
        this.account_balance = updatedBalance;
    }

    //Validating the initial input values
    private boolean validateAccountNo(String account_no) {
        return account_no != null && account_no.length() >= 4 && !account_no.isBlank();
    }
    private boolean validateAccountHolder(String account_holder) {
        return account_holder != null && !account_holder.isBlank();
    }
    private boolean validateAccountBalance(BigDecimal account_balance) {
        return account_balance != null && account_balance.compareTo(BigDecimal.ZERO)>=0;
    }

    //getter methods
    public String getAccountNo(){
        String maskedNumber = "X".repeat(account_no.length() - 4) + account_no.substring(account_no.length() - 4);
        return maskedNumber;
    }
    public String getAccountHolder(){
        return account_holder;
    }
    public BigDecimal getAccountBalance(){
        return account_balance;
    }

    //abstract methods
    public abstract void deposit(BigDecimal amount_deposit);
    public abstract BigDecimal withdraw(BigDecimal amount_withdraw);

    //concrete method
    public void display() {
        System.out.println("Bank Account Number  : " + getAccountNo());
        System.out.println("Bank Account Holder  : " + getAccountHolder());
        System.out.println("Bank Account Balance : " + getAccountBalance());
    }
}

class SavingsAccount extends BankAccount {
    private BigDecimal min_balance;
    private double interest_rate;

    SavingsAccount(String account_no, String account_holder, BigDecimal account_balance, BigDecimal min_balance, double interest_rate) {
        super(account_no, account_holder, account_balance);
        if(!validateMinimumAccountBalance(min_balance)){
            throw new IllegalArgumentException("Invalid minimum account balance");
        }
        if(!validateInterestRate(interest_rate)){
            throw new IllegalArgumentException("Invalid interest rate");
        }
        this.min_balance = min_balance;
        this.interest_rate = interest_rate;
    }

    //validating the minimum balance and interest rate
    private boolean validateMinimumAccountBalance(BigDecimal min_balance) {
        return min_balance != null && min_balance.compareTo(BigDecimal.ZERO)>=0;
    }
    private boolean validateInterestRate( double interest_rate) {
        return interest_rate>=0;
    }

    @Override
    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) { //amount to deposit must not be zero or negative
            System.out.println("Transaction failed: Invalid deposit amount");
            return;
        }
        BigDecimal updatedBalance = getAccountBalance().add(amount);
        //updating account balance after depositing
        updateAccountBalance(updatedBalance);
        System.out.println("Transaction successful");
    }

    @Override
    public BigDecimal withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) { //amount to withdraw must not be zero or negative
            System.out.println("Transaction failed: Invalid withdrawal amount");
            return getAccountBalance();
        }
        BigDecimal remainingBalance = getAccountBalance().subtract(amount);
        if (remainingBalance.compareTo(min_balance) < 0) { //remaining balance must not be lesser than minimum balance
            System.out.println("Transaction failed: Minimum balance requirement not met");
            return getAccountBalance();
        }
        //updating account balance after withdrawal
        updateAccountBalance(remainingBalance);
        System.out.println("Transaction successful");
        return remainingBalance;
    }

    //using the functional interface method
    void calculateAndAddInterest() {
        InterestCalculation interestCalculation = (balance, interestRate) -> balance.multiply(BigDecimal.valueOf(interestRate)).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal interest = interestCalculation.calculateInterest(getAccountBalance(), interest_rate);
        //updating account balance after adding interest
        updateAccountBalance(getAccountBalance().add(interest));
        System.out.println("Interest added: " + interest);
        System.out.println("Updated balance: " + getAccountBalance());
    }
}

class CurrentAccount extends BankAccount {
    private BigDecimal overdraft_limit;
    private BigDecimal transaction_fee;

    CurrentAccount(String account_no, String account_holder, BigDecimal account_balance, BigDecimal overdraft_limit, BigDecimal transaction_fee) {
        super(account_no, account_holder, account_balance);
        if (!validateOverdraftLimit(overdraft_limit)) {
            throw new IllegalArgumentException("Invalid overdraft limit");
        }
        if (!validateTransactionFee(transaction_fee)) {
            throw new IllegalArgumentException("Invalid transaction fee");
        }
        this.overdraft_limit = overdraft_limit;
        this.transaction_fee = transaction_fee;
    }

    //validating overdraft limit and transaction fee
    private boolean validateOverdraftLimit(BigDecimal overdraft_limit) {
        return overdraft_limit != null && overdraft_limit.compareTo(BigDecimal.ZERO) >= 0;
    }
    private boolean validateTransactionFee(BigDecimal transaction_fee) {
        return transaction_fee != null && transaction_fee.compareTo(BigDecimal.ZERO) >= 0;
    }

    @Override
    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Transaction failed: Invalid deposit amount");
            return;
        }
        BigDecimal updatedBalance = getAccountBalance().add(amount);
        //updating account balance after depositing
        updateAccountBalance(updatedBalance);
        System.out.println("Transaction successful");
    }

    @Override
    public BigDecimal withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Transaction failed: Invalid withdrawal amount");
            return getAccountBalance();
        }
        BigDecimal withdrawalAmount = amount.add(transaction_fee);
        BigDecimal remainingBalance = getAccountBalance().subtract(withdrawalAmount);
        BigDecimal minimumAllowedBalance = overdraft_limit.negate();
        if (remainingBalance.compareTo(minimumAllowedBalance) < 0) {
            System.out.println("Transaction failed: Overdraft limit exceeded");
            return getAccountBalance();
        }
        //updating account balance after withdrawal
        updateAccountBalance(remainingBalance);
        System.out.println("Transaction successful");
        return remainingBalance;
    }
}

class Task3 {
    public static void main(String[] args) {
        // Creating Savings Account
        SavingsAccount savingsAccount = new SavingsAccount("1234567890", "Shrae", new BigDecimal("10000"), new BigDecimal("1000"), 5.0);
        BankAccount account = savingsAccount;
        System.out.println("\n----- Initial Savings Account -----");
        account.display();
        account.deposit(new BigDecimal("2000")); //deposit
        account.withdraw(new BigDecimal("1000")); //withdraw
        savingsAccount.calculateAndAddInterest(); //calculate and add interest
        System.out.println("\n----- Final Savings Account -----");
        account.display(); //final display

        // Creating Current Account
        BankAccount currentAccount = new CurrentAccount("9876543210", "Shank", new BigDecimal("5000"), new BigDecimal("10000"), new BigDecimal("50"));
        System.out.println("\n----- Initial Current Account -----");
        currentAccount.display();
        currentAccount.deposit(new BigDecimal("2000")); //deposit
        currentAccount.withdraw(new BigDecimal("3000")); //withdraw
        System.out.println("\n----- Final Current Account -----");
        currentAccount.display();
    }
}
