package com.designpattern.structural.facade;

import com.designpattern.structural.facade.pagemaker.PageMaker;

public class Main {
    static void main() {
        PageMaker.makeWelcomePage("hyuki@example.com", "welcome.html");
    }
}
