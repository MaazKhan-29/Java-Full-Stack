package E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Child_Class;

import E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Parent_Class.BankAccount;

public class SavingAccount extends BankAccount {

    // Constructor to take values and pass it to Parent Constructor (Compulsory to implement otherwise error)
    public SavingAccount(String AccountNumber,double Balance){
        super(AccountNumber,Balance);
    }

    // Compulsory OverRide (otherwise error) : because it is abstract methods
    @Override
    public void deposit(double amount) {
        System.out.println("Deposited:"+amount+" at Saving Account");
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawn: "+amount+" from Saving Account");
    }
}
