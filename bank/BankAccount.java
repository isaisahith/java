package bank;
//ex 1:     // we need to create a bank account for the given user
// account will have the properties account_no, name, email, phone, branch, account bal
// account no. should be auto generated from 100, 101, 102 etc
// withdraw money (input int) -> we should check the balance before withdrawing the money
// add money (input amount) -> we should add the amount to the user account


import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private int account_no;
    private String name;
    private String email;
    private String phoneNo;
    private String branch;
    private int account_bal;
    private static int account_no_variable = 100;
    private List<Loan> loans = new ArrayList<>();

    public BankAccount(String name, String email, String phoneNo, String branch, int account_bal){
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.branch = branch;
        this.account_bal = account_bal;
        this.account_no = account_no_variable+1;
        BankAccount.account_no_variable++;
    }
    // encapsulation
    public int getAccount_no(){
        return this.account_no;
    }

    public void setAccount_no(int acc_no){
        this.account_no = acc_no;
    }

    // getters and setters for remaining properties


    //withdraw money
    public void withDraw(int amount){
        if(this.account_bal>=amount){
            this.account_bal -=amount;
            System.out.println("Withdrawing the amount: "+amount);
        }else{
            System.out.println("Insufficient balance");
        }
    }

    //add money (input amount) -> we should add the amount to the user account
    public void addMoney(int amount){
        this.account_bal+=amount;
    }

    public int createLoan(int amount){
        Loan loan = new Loan(amount);
        this.loans.add(loan);
        return  loan.getId();
    }

    // get account details
    public void getAccountDetails(){
        System.out.println("*********** Your account details *************");
        System.out.println("Account no : "+this.account_no);
        System.out.println("Name: "+this.name);
        System.out.println("email: "+this.email);
        System.out.println("Branch : "+this.branch);
        System.out.println("Account bal: "+this.account_bal);

    }
}
