package E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Parent_Class;

abstract public class BankAccount {
    private String AccountNumber;
    private double Balance;

    abstract public void deposit(double amount);
    abstract public void withdraw(double amount);

    public BankAccount(String AccountNumber, double Balance){
        this.AccountNumber=AccountNumber;
        this.Balance=Balance;
    }

}
