package com.pluralsight;

public abstract class Asset {
    protected String description, dateAcquired;
    protected double originalValue;

    public Asset(String description, String dateAcquired, double originalValue) {
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalValue = originalValue;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateAcquired() {
        return dateAcquired;
    }

    public void setDateAcquired(String dateAcquired) {
        this.dateAcquired = dateAcquired;
    }

    public double getOriginalValue() {
        return originalValue;
    }

    public void setOriginalValue(double originalValue) {
        this.originalValue = originalValue;
    }

    public abstract double getValue();
}
