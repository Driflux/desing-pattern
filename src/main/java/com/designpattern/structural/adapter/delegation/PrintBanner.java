package com.designpattern.structural.adapter.delegation;

import com.designpattern.structural.adapter.Banner;

public class PrintBanner extends Print{
    private Banner banner;

    PrintBanner(String string) {
        this.banner = new Banner(string);
    }

    @Override
    public void printWeak() {
        banner.showWithParent();
    }

    @Override
    public void printString() {
        banner.showWithAster();
    }
}
