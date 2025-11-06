/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

import java.text.NumberFormat;
import java.util.Locale;

public class Bank {
    public static void main(String[] args) {
        Account[] accounts = new Account[4]; // NOMOR 3 LATIHAN 2 BANK
        accounts[0] = new SavingsAccount("SA001", 1_000_000.0, 0.05);
        accounts[1] = new CheckingAccount("CA001", 2_000_000.0, 500_000.0);
        accounts[2] = new SavingsAccount("SA002", 1_500_000.0, 0.03);
        accounts[3] = new CheckingAccount("CA002", 1_000_000.0, 300_000.0);

        for (Account acc : accounts) {
            System.out.println(acc);

            if (acc instanceof SavingsAccount) {
                SavingsAccount sa = (SavingsAccount) acc; // casting
                sa.addInterest();
                System.out.println("Setelah bunga ditambahkan: " + sa);
            }

            System.out.println();
        }
    }
}

class Account { // NOMOR 1 LATIHAN 2 BANK
    String accNo;
    double balance;
    static final Locale LOCALE_ID = new Locale("id", "ID");
    static final NumberFormat RUPIAH = NumberFormat.getCurrencyInstance(LOCALE_ID);

    Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return accNo + " | Saldo: " + RUPIAH.format(balance);
    }
}

class SavingsAccount extends Account { // NOMOR 2 LATIHAN 2 BANK
    double interestRate;

    SavingsAccount(String accNo, double balance, double interestRate) {
        super(accNo, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        balance += balance * interestRate;
    }

    @Override
    public String toString() {
        return accNo + " | Saldo: " + RUPIAH.format(balance) + " | Bunga: " + (interestRate * 100) + "%";
    }
}

class CheckingAccount extends Account { // NOMOR 3 LATIHAN 2 BANK
    double overdraftLimit;

    CheckingAccount(String accNo, double balance, double overdraftLimit) {
        super(accNo, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String toString() {
        return accNo + " | Saldo: " + RUPIAH.format(balance)+ " | Batas Overdraft: " + RUPIAH.format(overdraftLimit);
    }
}


