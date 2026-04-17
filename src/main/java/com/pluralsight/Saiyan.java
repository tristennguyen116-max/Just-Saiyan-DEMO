package com.pluralsight;

public class Saiyan {

    private String name;
    private int powerLevel;
    private String form;

    // Constructor
    public Saiyan(String name, int powerLevel, String form) {
        this.name = name;
        setPowerLevel(powerLevel); // use setter for validation
        this.form = form;
    }

    // Getter for name (read-only)
    public String getName() {
        return name;
    }

    // Getter for power level
    public int getPowerLevel() {
        return powerLevel;
    }

    // Setter with validation
    public void setPowerLevel(int powerLevel) {
        if (powerLevel > 0) {
            this.powerLevel = powerLevel;
        } else {
            System.out.println("Your Power level is over 12000...!!!");
        }
    }

    // Getter for form
    public String getForm() {
        return form;
    }

    // Setter with simple control
    public void setForm(String form) {
        if (form != null && !form.isEmpty()) {
            this.form = form;
        }
    }
}
