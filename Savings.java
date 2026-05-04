/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC330L 2.2 project Interfaces and Polymorphism 
Savings class for saving accounts. This class has a set interest rate variable
to bring some realism to the program, eventually I would like to implement a 
projected increase display that multiplies the users balance from the interest */
public class Savings extends Account{
    private static final double INTEREST = 0.04;

    public Savings(String accountNum, double balance, User user) {
        super(accountNum, balance, user); 
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Savings");
        System.out.println("\nInterest rate: %"+(INTEREST * 100)+ "%");
    }
}
