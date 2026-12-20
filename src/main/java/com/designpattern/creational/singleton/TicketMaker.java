package com.designpattern.creational.singleton;

import java.util.concurrent.atomic.AtomicInteger;

public class TicketMaker {
    private static TicketMaker INSTANCE;
    private final AtomicInteger ticket;


    private TicketMaker() {
        ticket = new AtomicInteger(1000);
    }


    public int getTicket() {
        return ticket.getAndIncrement();
    }

    public static synchronized TicketMaker getInstance() {
        if(INSTANCE == null) {
            INSTANCE = new TicketMaker();
        }
        return INSTANCE;
    }
}
