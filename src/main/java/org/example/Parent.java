package org.example;


public class Parent {

    public final void displayMessage() {
        System.out.println("This is a final method");
    }
}

class Child extends Parent {

    public final void displayMessag() {
        System.out.println("This is different method");
        System.out.println("Thsdfse");
    }
}

