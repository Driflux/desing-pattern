package com.designpattern.creational.factorymethod;

public class Main {
    static void main() {
        Factory factory = new IDCardFactory();
        Product card1 = factory.create("Youngin Kim");
        Product card2 = factory.create("Heungmin Son");
        Product card3 = factory.create("Kane");

        card1.use();
        card2.use();
        card3.use();
    }
}
