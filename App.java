/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC330L 2.2 project Interfaces and Polymorphism 
Main application class */
import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\nAmarren Hopkins Week 2 Project \n");
        //introduction 
        System.out.println("    Welcome to Amarren Banking\n");
        System.out.println("This program will allow you to view created bank information\n");
        Scanner input = new Scanner(System.in);
        int counter;
        //getting user inputs for the account
        System.out.println("How many accounts do you want?");
        counter = input.nextInt();
        input.nextLine();
        //Array to hold accounts aswell as loop to get the account information
        ArrayList<Account> accounts = new ArrayList<>();
        ArrayList<Transactions> transactions = new ArrayList<>();
       
        int loop = 0;
        while(loop < counter){
            System.out.println("What is your name? ");
            String name = input.nextLine();
            User user = new User(name);
            
            System.out.println("What would you like your account number to be?" );
            String accountNum = input.nextLine();

            System.out.println("How much money would you like to put in if any? ");
            double bal = input.nextDouble();

            System.out.println("What type of account will this be? (1 = checking 2 = savings)");
            int accType = input.nextInt();
            //actual bank account creation
            Account account;
            //if and elses for the account types to create correct acount
            if(accType == 1 ){
                account = new Checking(accountNum,bal,user, 500);
            } else{
                account = new Savings(accountNum, bal, user);
            }
            //polymorphism is here 
            accounts.add(account);
            transactions.add(account);

            input.nextLine();
            loop++;
        }
        //displaying all accounts information and allowing for additonal 
        //withdrawls or deposits 
        loop = 0;

        System.out.println("Next you will be able to deposit or withdraw any money from the accounts created.\n they will be numbered by when they were entered");
        while(loop < transactions.size()){
            Transactions t = transactions.get(loop);
            //this will let the user know which account they are depositing or
            //withdrawing from 
            System.out.println("Account: "+(loop+1));
            System.out.println("Enter the amount you would like to deposit if any.");
            double deposit = input.nextDouble();
            t.deposit(deposit);

            System.out.println("Enter the amount you would like to withdraw if any.");
            double withdrawl = input.nextDouble();
            t.withdrawl(withdrawl);

            System.out.println();
            input.nextLine();
            loop++;
        }
        loop = 0;
        System.out.println("Displaying all account information");
        while(loop < accounts.size()){
            accounts.get(loop).display();
            loop++;
        }
    }
}

