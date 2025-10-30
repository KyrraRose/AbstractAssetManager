package com.pluralsight;

public class Cash extends Asset {

    public Cash(String description, String dateAcquired, double originalValue) {
        super(description, dateAcquired, originalValue);
    }

    @Override
    public double getValue() {
        return this.originalValue;
    }
}
