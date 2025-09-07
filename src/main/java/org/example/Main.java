package org.example;

import java.sql.SQLException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) throws SQLException {
        Scanner in = new Scanner(System.in);
        ContactLogic con = new ContactLogic();
        while (true) {
            System.out.print("""
                    1. Add new Contact
                    2. View All Contacts
                    3  Search a Contact
                    4. Update a Contact
                    5. Delete a contact
                    6. Exit
                    """);
            System.out.print("Please enter an option: ");
            int choice = in.nextInt();
            in.nextLine();
            boolean exit = false;
            switch (choice) {
                case 1:
                    try {
                        con.addContact(UserInputs.name(), UserInputs.phone(), UserInputs.email());
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 2:
                    try {
                        con.viewContact();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 3:
                    try {
                        con.searchContact(UserInputs.contact_ID());
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Enter the Contact_ID: ");
                        int contact_ID = in.nextInt();
                        System.out.println("Enter value to update :");
                        System.out.println("""
                                1. Name
                                2. Phone
                                3. Email""");
                        System.out.print("Enter an option: ");
                        int ch = in.nextInt();
                        in.nextLine();
                        switch (ch) {
                            case 1:
                                System.out.print("Enter Name: ");
                                String name = in.nextLine();
                                con.updateContact(contact_ID, ContactField.NAME, name);
                                break;
                            case 2:
                                System.out.print("Enter Phone: ");
                                String phone = in.nextLine();
                                con.updateContact(contact_ID, ContactField.PHONE_NUMBER, phone);
                                break;
                            case 3:
                                System.out.print("Enter Email: ");
                                String email = in.nextLine();
                                con.updateContact(contact_ID, ContactField.EMAIL_ADDRESS, email);
                                break;
                            default:
                                System.out.println("Wrong Input");
                                break;
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 5:
                    con.deleteContact(UserInputs.contact_ID());
                    break;
                default:
                    System.out.println("Exiting....");
                    exit = true;
                    break;
            }
            if (exit) break;
        }
        con.close();
        in.close();
    }
}