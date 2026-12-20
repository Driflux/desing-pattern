package com.designpattern.creational.abstractfactory.divfactory;

import com.designpattern.creational.abstractfactory.factory.Factory;
import com.designpattern.creational.abstractfactory.factory.Link;
import com.designpattern.creational.abstractfactory.factory.Page;
import com.designpattern.creational.abstractfactory.factory.Tray;

public class DivFactory extends Factory {
    @Override
    public Link createLink(String caption, String url) {
        return new DivLink(caption, url);
    }

    @Override
    public Tray createTray(String caption) {
        return new DivTray(caption);
    }

    @Override
    public Page createPage(String title, String author) {
        return new DivPage(title, author);
    }
}
