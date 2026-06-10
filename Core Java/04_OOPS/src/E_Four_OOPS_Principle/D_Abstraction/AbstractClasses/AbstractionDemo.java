package E_Four_OOPS_Principle.D_Abstraction.AbstractClasses;

import E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Child_Class.CurrentAccount;
import E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Child_Class.SavingAccount;
import E_Four_OOPS_Principle.D_Abstraction.AbstractClasses.Parent_Class.BankAccount;

public class AbstractionDemo {

    static void main() {

        CurrentAccount currentAccount=new CurrentAccount("HFSDSDJKBSKJNP",264126);
        currentAccount.deposit(6562);
        currentAccount.withdraw(151559);

        BankAccount currentAccount1=new CurrentAccount("SKDNSOISOF",658144);
        currentAccount1.deposit(6545462);
        currentAccount1.withdraw(323216559);



        SavingAccount savingAccount=new SavingAccount("SGHSNSOIBSOFBSO",26315131);
        savingAccount.deposit(5631540);
        savingAccount.withdraw(6631154);

        BankAccount savingAccount1=new SavingAccount("OOIASOIION",55631654);
        savingAccount1.deposit(5631540);
        savingAccount1.withdraw(6631154);
    }
}
