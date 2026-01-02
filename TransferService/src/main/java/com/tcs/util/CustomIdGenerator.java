package com.tcs.util;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class CustomIdGenerator {

    public Object generateCustomerID(Long id) {
        int random  = (int) (Math.random() * 1000);
        return "CUST"+random;
    }

    public Object generate(SharedSessionContractImplementor session, Object object) {
        int random  = (int) (Math.random() * 1000);
        return "CUST"+random;
    }

}
