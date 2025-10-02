package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone myPhone = new CellPhone();

        System.out.print("What is the serial number?: ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();

        myPhone.setSerialNumber(serialNumber);

        //model
        System.out.print("What is the model?: ");
        String model = scanner.nextLine();

        //carrier
        System.out.print("What is the carrier?: ");
        String carrier = scanner.nextLine();

        //phone number
        System.out.print("What is your phone number?: ");
        String phoneNumber =  scanner.nextLine();

        //owner
        System.out.print("who is the owner?: ");
        String owner = scanner.nextLine();
    }
}
