package bank;

import ParkingLot.ParkingLot;

public class Client {
    public static void main(String[] args){
        Bank bank = new Bank("ICICI", "Pune");

        int acc_no = bank.createBankAccount("Sai", "sai@gmail.com", "97883498279", 1000);
        System.out.println(acc_no);

        BankAccount bankAccount = bank.getBankAccount(acc_no);
        bankAccount.getAccountDetails();

        int load_id = bank.createLoan(101, 1000);
        System.out.println("Loan id :"+load_id);

    }
}


