package com.App;

import com.model.Account;
import com.user.HibernateUtil;
import com.impl.Rbi;
import java.util.Scanner;
import org.hibernate.Session;

public class Sbi implements Rbi {

    Scanner sc = new Scanner(System.in);
    Account acc = new Account();
	Session session =HibernateUtil.getSessionFactory().openSession();

    public void createAccount() {
    	
    	
        System.out.print("Enter Account Number: ");
        acc.setAccNo(sc.nextLong());
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        acc.setName(sc.nextLine());
        System.out.print("Enter Mobile Number: ");
        acc.setMobNo(sc.nextLine());
        System.out.print("Enter Aadhar Number: ");
        acc.setAdharNo(sc.nextLine());
        System.out.print("Enter Gender: ");
        acc.setGender(sc.nextLine());
        System.out.print("Enter Age: ");
        acc.setAge(sc.nextInt());
        System.out.print("Enter Initial Balance: ");
        acc.setBalance(sc.nextDouble());
        
        session.persist(acc);
        session.beginTransaction().commit();
        System.out.println(" Account created successfully!");
    }

    public void displayAllDetails() {
    	
    	
        System.out.println("==== Account Details ====");
        System.out.println("Account Number: " + acc.getAccNo());
        System.out.println("Name: " + acc.getName());
        System.out.println("Mobile Number: " + acc.getMobNo());
        System.out.println("Aadhar Number: " + acc.getAdharNo());
        System.out.println("Gender: " + acc.getGender());
        System.out.println("Age: " + acc.getAge());
        System.out.println("Balance: " + acc.getBalance());
    }

    public void depositeMoney() {
    	
    	
        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();
        acc.setBalance(acc.getBalance() + amt);
        System.out.println(" " + amt + " deposited successfully.");
    }

    public void withdrawal() {
    	
    	
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();
        if (amt <= acc.getBalance()) {
            acc.setBalance(acc.getBalance() - amt);
            System.out.println(" " + amt + " withdrawl successfully.");
        } else {
            System.out.println(" Insufficient balance.");
        }
    }

    public void balanceCheck() {
        System.out.println("Current Balance: " + acc.getBalance());
    }
}
