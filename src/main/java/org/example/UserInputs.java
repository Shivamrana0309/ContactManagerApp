package org.example;

import java.util.Scanner;

public class UserInputs {
    static Scanner in = new Scanner(System.in);
    public static String name(){
        System.out.print("Enter the name of the Person: ");
        return in.nextLine();
    }
    public static String phone(){
        System.out.print("Enter the Phone number: ");
        return in.nextLine();
    }
    public static String email(){
        System.out.print("Enter the Email of the Person: ");
        return in.nextLine();
    }
    public static int contact_ID(){
        System.out.print("Enter the Contact_ID: ");
        int id = in.nextInt();
        in.nextLine();
        return id;
    }
}
