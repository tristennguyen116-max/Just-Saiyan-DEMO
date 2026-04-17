package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Saiyan Goku = new Saiyan("Goku", 9000, "Base");

        // Read Power Level
        System.out.println("Power Level: " + Goku.getPowerLevel());

        // Power Up
        Goku.setPowerLevel(15000);
        System.out.println("New Power Level: " + Goku.getPowerLevel());

        // Invalid Power level
        Goku.setPowerLevel(-500);

        // Transform
        Goku.setForm("Super Saiyan");
        System.out.println("Current Form: " + Goku.getForm());
    }
}