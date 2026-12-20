package com.designpattern.creational.singleton;

public enum Singleton2 {
    INSTANCE;

    Singleton2() {
        System.out.println("인스턴스를 생성했습니다.");
    }
}
