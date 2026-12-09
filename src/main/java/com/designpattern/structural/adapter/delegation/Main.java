package com.designpattern.structural.adapter.delegation;

public class Main {
    static void main() {
        Print p = new PrintBanner("Hello");
        p.printWeak();
        p.printString();
    }
}
