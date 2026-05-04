/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC330L 2.2 project Interfaces and Polymorphism 
class for checking accounts, this class contains an overdraft variable 
that allows the user to take out money they don't have at a set limit */
public class Checking extends Account{
    private static final double Overdraft = 500;
    private double overdraftused = 0;

    public Checking(String accountNum, double balance, User user, double overdraft) {
        super(accountNum, balance, user);
        
    }
    //if the user hasn't gone over the overdraft limit and want to 
    //take money out they don't have

    @Override
    public void withdrawl(double amount){
        //variable to determine how much overdraft was used if any(had to look this up)
        double available = Balance + (Overdraft - overdraftused);

        if(amount <= Balance){
            Balance -= amount;
            System.out.println("You withdrew $"+amount);

        }else if (amount <= available) {
            double fromBal = Balance;
            double fromOD = amount - Balance;

            Balance =0;
            overdraftused += fromOD;

            System.out.println("You withdrew $"+amount);
            System.out.println("From your balance $"+fromBal+"\nFrom overdraft limit $"+fromOD);
        } else {
            System.out.println("You have reached your overdraft limit.");
        }
    }
    //display override
    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Checking");
        System.out.println("\nOverdraft limit: $"+Overdraft);
        System.out.println("Overdraft used: "+overdraftused);
        System.out.println("Overdraft remaining: "+(Overdraft - overdraftused));
    }
}