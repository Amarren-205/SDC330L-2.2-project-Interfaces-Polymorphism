/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC330L 2.2 project Interfaces and Polymorphism 
composition class just cause i needed one */
public class User {
    private String Name; 
    
    public User(String name){
        Name = name;
    }
    public String getName(){
        return Name;
    }
    public void setName(String name){
        Name = name;
    }

@Override
public String toString(){
    return Name;
}
}