package com.designpattern.behavioral.templatemethod;

public class Main {
    static void main() {
        AbstractDisplay d1 = new CharDisplay('H');

        AbstractDisplay d2 = new StringDisplay("Hello, world.");

        d1.display();
        d2.display();
    }
}
