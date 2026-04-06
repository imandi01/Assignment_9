package com.example;

public class Main {

    public static void main(String[] args) {

        /*
         * Abstract Factory Pattern:
         * Creates matching sets of garments (Top, Pants, Shoes)
         * Ensures all items belong to the same style
         * Allows adding new styles without modifying existing code
         */

        GarmentFactory factory;

        // Change style here to test:
        factory = new ProfessionalFactory();
        // factory = new CasualFactory();
        // factory = new PartyFactory();

        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        top.wear();
        pants.wear();
        shoes.wear();
    }
}