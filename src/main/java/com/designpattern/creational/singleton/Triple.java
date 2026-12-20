package com.designpattern.creational.singleton;

import java.util.Map;

public class Triple {
    private static final Map<String, Triple> INSTANCE = Map.of(
            "ALPHA", new Triple(),
            "BETA", new Triple(),
            "GAMMA", new Triple()
    );

    private Triple() {
    }

    public static Triple getInstance(String name) throws Exception {
        if (!INSTANCE.containsKey(name)) {
            System.out.println("인스턴스가 없습니다.");
            throw new Exception("해당 이름의 인스턴스가 없습니다.");
        }
        return INSTANCE.get(name);
    }
}
