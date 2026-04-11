/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package progproject;

import java.util.*;

class Check {

    String storedusername;
    String storedpassword;
    String storedcellphonenumber;
    String storedname;

    Scanner scanuser = new Scanner(System.in);

    boolean checkusername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            return true;
        } else {
            return false;
        }

    }

    boolean checkpasswordcomplexity(String password) {
        if (password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[^a-zA-Z0-9].*") && password.length() >= 8) {

            return true;
        } else {

        }
        return false;
    }

    boolean checkcellphonenumber(String cellphonenumber) {
        if (cellphonenumber.matches("^\\+27[0-9]{9}$")) {
            return true;
        } else {

            return false;
        }

    }

    void registeruser() {
        System.out.println("======Register=====");
        System.out.println("Enter Name and Surname");
        String name = scanuser.nextLine();
        System.out.println("Enter username");
        String username = scanuser.nextLine();
        if (checkusername(username)) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");

        }

        System.out.println("Enter password");
        String password = scanuser.nextLine();
        if (checkpasswordcomplexity(password)) {
            System.out.println("Password successfully captured");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least 8 characters, a capital letter, a number and a special character");
       
        }

        System.out.println("Enter phone number");
        String cellphonenumber = scanuser.nextLine();
        if (checkcellphonenumber(cellphonenumber)) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("The phone number incorrectly formatted or does not contain international code");
       
        }

        storedusername = username;
        storedpassword = password;
        storedcellphonenumber = cellphonenumber;
        storedname = name;
        if (checkusername(username) && checkpasswordcomplexity(password) && checkcellphonenumber(cellphonenumber)) {
            System.out.println("registration success");
        } else {
            System.out.println("registration failed, try again");

        }
        
    }

    boolean userlogin() {

        System.out.println("======Login=====");
        System.out.println("Enter username");
        String username = scanuser.nextLine();
        System.out.println("Enter password:");
        String password = scanuser.nextLine();

        if (username.equals(storedusername) && password.equals(storedpassword)) {
            System.out.println("Welcome " + storedname + " It's great to see you again ");

        } else {
            System.out.println("Username or password is incorrect");
        }
        return false;

    }

   
}
/**
 *
 * @author Student
 */
public class Progproject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner enterMenu = new Scanner(System.in);
        Check chatApp = new Check();
        int choice;
        do {
            System.out.println("======MENU======");
            System.out.println("1:Register");
            System.out.println("2:Login");
            System.out.println("3:Exit");
            System.out.println("Enter Meun option");
            choice = enterMenu.nextInt();
            switch (choice) {
                case 1:
                    chatApp.registeruser();
                    break;
                case 2:
                    chatApp.userlogin();
                    break;
                case 3:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 3);
        enterMenu.close();    }
    
}
