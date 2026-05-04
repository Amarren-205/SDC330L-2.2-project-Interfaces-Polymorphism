/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC330L 2.2 project Interfaces and Polymorphism 
abstract class because I needed one. This allows the user to withdraw or deposit
into accounts post creation though I don't know how to allow the user to 
choose which account they want. */
interface Transactions {
    void deposit(double amount);
    void withdrawl(double amount);
}
