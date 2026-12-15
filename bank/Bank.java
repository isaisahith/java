package bank;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// to create the bank account
public class Bank {
    private String name;
    private String branch;
    private Map<Integer, BankAccount> bankAccountMap = new HashMap<>();

    public Bank(String name, String branch){
        this.name = name;
        this.branch = branch;
    }

    public int createBankAccount(String name, String email, String phone, int account_bal){
        BankAccount bankAccount = new BankAccount(name, email, phone, this.branch, account_bal);
        int acc_no = bankAccount.getAccount_no();
        bankAccountMap.put(acc_no, bankAccount);
        return  acc_no;
    }

    public BankAccount getBankAccount(int acc_no){
        BankAccount bankAccount = bankAccountMap.get(acc_no);

        return bankAccount;

    }

    public void withDraw(int acc_no, int amount){
        BankAccount bankAccount = bankAccountMap.get(acc_no);
        if(bankAccount==null){
            System.out.println("Incorrect bank acount");
            return;
        }
        bankAccount.withDraw(amount);
    }

    public void addAmount(int acc_no, int amount){
        BankAccount bankAccount = bankAccountMap.get(acc_no);
        if(bankAccount==null){
            System.out.println("Incorrect bank acount");
            return;
        }
        bankAccount.addMoney(amount);
    }

    public int createLoan(int acc_no, int amount){
        return bankAccountMap.get(acc_no).createLoan(amount);
    }


    public String getName() {
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getBranch(){
        return this.branch;
    }

    public void setBranch(String branch){
        this.branch = branch;
    }

}

// DSA
// merge sort and quick sort
// TC
