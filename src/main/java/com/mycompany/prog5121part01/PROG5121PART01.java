/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog5121part01;
import java.util.Scanner;
import java.util.regex.Pattern;
/**
 *
 * @author Student
 */
public class PROG5121PART01 {
    static Scanner input = new Scanner (System.in);
    
          // Check if the Username contains "_" and max 5 characters 
         public static boolean checkUsername (String Username) {
             return Username.contains ("_") && Username.length() <= 5;
             
             
         } 
         
         
         
        // Check if the Password has at least 6 characters 
         public static boolean checkPasswordComplexity (String Password) {
             String regex = "^(?=.[A-Z])(?=.\\d)(?=.*[@#$%^&+=!]).{8,}$";
             return Pattern.matches(regex, Password);
             
         }
         
         // Check if the PhoneNumber is valid (+27 followed by 9 digits)
         public static boolean checkPhoneNumber (String PhoneNumber) {
             String regex = "^\\+27\\d{9}$";
             return Pattern.matches(regex, PhoneNumber);
         }
         
         // Register user and validate username and the password 
         public static String registerUser(String Username, String Password){
             if(!checkUsername(Username)) {
                 return "Username is not correct. Must have _ and max 5 characters";
                 
             }
             return "Username or Password sucessfully captured. User registered!";
          
         }
         
         // Login user by checking stored the Username and Password 
         public static boolean loginUser(String Username, String Password, String storedUsername, String storedPassword){
             return Username.equals(storedUsername) && Password.equals(storedPassword);
         }
          
         //Show the login message
         public static String returnLoginStatus(boolean status) {
             if (status) {
                 return "Login successful! Welcome back!";
             }else { 
                 return "Username or Password incorrect,please try again.";
                 
             }
         }
          
         // ---------------------Main Method ------------------
         public static void main(String[] args) {
             
             String storedUsername ="";
             String storedPassword ="";
             String PhoneNumber ="";
             
        
         //---------------Registration-------------------
         //Loop until valid password 
         String username;
         while (true) {
          System.out.print("Enter Username (must contain '_' and max 5 characters): ");
          username = input.nextLine();
          if (checkUsername(username)) break;
          System.out.println("Invalid username. Example: user_");
          
         }
          // Loop until valid password 
          String Password;
          while (true) {
              System.out.print("Enter Password (8+ characters, 1 capital, 1 number, 1 special character): ");
              Password = input.nextLine();
              if (checkPasswordComplexity(Password)) break;
              System.out.println("Invalid password. Example: Password1!");
              
          }
          
          // Register user 
          String registerMessage = PROG5121PART01.registerUser(username, Password);
          System.out.println(registerMessage);
          storedUsername = username;
          storedPassword = Password;
          
          // Loop until valid PhoneNumber
          while (true) {
              System.out.print("Enter PhoneNumber (+27 followed by 9 digits): ");
              PhoneNumber = input.nextLine();
              if (checkPhoneNumber(PhoneNumber)){
                  System.out.println("PhoneNumber successfully added. ");
                  break;
             }
               System.out.println("Invalid number. Must start with +27 and have 9 digits. Example: +27602011967");
          }
          
          //----------------Login Section-------------------
          System.out.println("\nLogin");
          
          String loginUser;
          String loginPassword;
          boolean status;
          
          while (true){
           System.out.print("Enter Username: ");
           loginUser = input.nextLine();
           
           System.out.print("Enter Password: ");
           loginPassword = input.nextLine();
           
           status = PROG5121PART01.loginUser(loginUser, loginPassword, storedUsername, storedPassword);
             
              System.out.println(PROG5121PART01.returnLoginStatus(status));
               
              if (status) break; // stop loop on successful login 
                   
          }
          
         }
           
           
          
          
          
          
                      
             
             
             
             
         }
         
         

 
  

