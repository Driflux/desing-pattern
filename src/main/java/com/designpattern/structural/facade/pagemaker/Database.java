package com.designpattern.structural.facade.pagemaker;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Database {
    private Database() {

    }

    public static Properties getProperties(String dbname) throws IOException {
        Properties prop = new Properties();
        try (var in = Database.class.getResourceAsStream("/facade/" + dbname+".txt")){
            if(in == null) throw new FileNotFoundException(dbname+".txt");
            prop.load(in);
        }
        return prop;
    }

}
