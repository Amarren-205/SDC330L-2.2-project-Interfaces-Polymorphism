/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC330L 2.2 project Interfaces and Polymorphism 
base class for the bank accounts  */
public class Account implements Transactions{
    protected String AccountNum;
    protected double Balance;
    protected User User;

    public Account(String accountNum, double balance, User user){
        AccountNum = accountNum;
        Balance = balance;
        User = user;
    }
    // the implements are here
    @Override
    public void deposit(double amount){
        Balance += amount;
        System.out.println("You've successfully deposited $"+amount);
    }
    @Override
    public void withdrawl(double amount){
        // if else for if they don't have enough money deposited can't just pull money out
        if (amount <= Balance){
            Balance -= amount;
        System.out.println("You've successfully withdrawn $"+amount);
        }else {
            System.out.println("Insufficent funds, withdrawl denied");
        }
    }
    //regular set and gets
    public String getAccountNum() {
        return AccountNum;
    }
    public void setAccountnum(String accountNum){
        AccountNum = accountNum;
    }
    public double getBalance() {
        return Balance;
    }
    public void setBalance(double balance) {
        Balance = balance;
    }
    public User getUser(){
        return User;
    }
    public void setUser(User user){
        User = user;
    }
    //display method not sure if I could have used a toString but i prefer and 
    //am more comfortable with display methods
    public void display() {
        System.out.println("    Account Information    ");
        System.out.println("Name: "+User.getName()+
    "\nAccount number: "+AccountNum+
    "\nBalance: $"+Balance);
    }
}

