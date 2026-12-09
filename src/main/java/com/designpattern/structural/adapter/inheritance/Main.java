package com.designpattern.structural.adapter.inheritance;

public class Main {
    static void main() {
        Print p = new PrintBanner("Hello");
        p.printWeak();
        p.printString();
    }
}
