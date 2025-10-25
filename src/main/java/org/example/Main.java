package org.example;

public class Main{
    public static void main(String[] args) {


        Bank account = new Bank("1488");
        Parent Family = new Parent();
        Child child = new Child();


        System.out.println("Номер счета: " + account.getAccountNumber());

        Family.displayMessage();

        child.displayMessage();
        child.displayMessag();

    }


}