package com.designpattern.creational.factorymethod;

public class IDCardFactory extends Factory {
    private int serial = 100;
    
    @Override
    protected synchronized Product createProduct(String owner) {
        return new IDCard(owner, serial++);
    }

    @Override
    protected void registerProduct(Product product) {
        System.out.println(product + "을 등록했습니다.");
    }
}
