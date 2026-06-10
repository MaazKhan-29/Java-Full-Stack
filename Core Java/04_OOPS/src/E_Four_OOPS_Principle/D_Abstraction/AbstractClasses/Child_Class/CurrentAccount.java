package E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Child_Class;

import E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Parent_Class.BankAccount;

public class CurrentAccount extends BankAccount {

    public CurrentAccount(String AccountNumber,double Balance){
        super(AccountNumber,Balance);
    }


    @Override
    public void deposit(double amount) {
        System.out.println("Deposited:"+amount+" at Current Account");
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawn: "+amount+" from Current Account");
    }

}
