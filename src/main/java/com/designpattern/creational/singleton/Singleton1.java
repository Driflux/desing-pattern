package com.designpattern.creational.singleton;

public class Singleton1 {
    private Singleton1() {
        System.out.println("인스턴스를 생성했습니다.");
    }

    private static class Holder{
        private static final Singleton1 INSTANCE = new Singleton1();
    }
    public static Singleton1 getInstance() {
        return Holder.INSTANCE;
    }
}
