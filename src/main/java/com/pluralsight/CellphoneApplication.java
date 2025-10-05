package com.pluralsight;

import java.awt.*;
import java.util.Scanner;

public class CellphoneApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone phone = new CellPhone();

        System.out.print("What is the serial number? ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine(); // eat newline

        System.out.print("What model is the phone? ");
        String model = scanner.nextLine();

        System.out.print("Who is the carrier? ");
        String carrier = scanner.nextLine();

        System.out.print("What is the phone number? ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Who is the owner of the phone? ");
        String owner = scanner.nextLine();

        // Set values using setters
        phone.setSerialNumber(serialNumber);
        phone.setModel(model);
        phone.setCarrier(carrier);
        phone.setPhoneNumber(phoneNumber);
        phone.setOwner(owner);

        // Output phone info with getters
        System.out.println("\n--- Phone Details ---");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());

        scanner.close();
        // First phone
        CellPhone cellPhone1 = new CellPhone();
        cellPhone1.setSerialNumber(1111111);
        cellPhone1.setModel("iPhone 13");
        cellPhone1.setCarrier("AT&T");
        cellPhone1.setPhoneNumber("888-111-1111");
        cellPhone1.setOwner("Alice");

        // Second phone
        CellPhone cellPhone2 = new CellPhone();
        cellPhone2.setSerialNumber(2222222);
        cellPhone2.setModel("Samsung Galaxy S22");
        cellPhone2.setCarrier("Verizon");
        cellPhone2.setPhoneNumber("888-222-2222");
        cellPhone2.setOwner("Bob");

        // Phones dial each other
        cellPhone1.dial(cellPhone2.getPhoneNumber());
        cellPhone2.dial(cellPhone1.getPhoneNumber());
    }
}



