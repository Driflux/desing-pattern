package com.designpattern.structural.adapter.inheritance;

import com.designpattern.structural.adapter.Banner;

public class PrintBanner extends Banner implements Print{
    public PrintBanner(String string) {
        super(string);
    }

    @Override
    public void printWeak() {
        showWithParent();
    }

    @Override
    public void printString() {
        showWithAster();
    }

}
