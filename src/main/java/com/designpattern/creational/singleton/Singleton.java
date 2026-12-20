package com.designpattern.creational.singleton;

public class Singleton {
    private static Singleton singleton = new Singleton();
    private Singleton() {
        System.out.println("인스턴스를 생성");
    }

    public static Singleton getInstance() {
        return singleton;
    }
}
