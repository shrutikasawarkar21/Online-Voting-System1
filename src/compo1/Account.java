package compo1;

import java.util.Scanner;

public class Account {
    Scanner sc=new Scanner(System.in);
    private int accno,balance;
    private String acctype;
    public void readAccDetails(){
        System.out.println("Enter account number:");
        accno= sc.nextInt();
        System.out.println("Enter balance:");
        balance= sc.nextInt();
        System.out.println("Enter account type");
        acctype= sc.next();

    }
    public void showAccDetails(){
        System.out.println("Account number is:"+accno);
        System.out.println("Current balance is:"+balance);
        System.out.println("Account type is:"+acctype);
    }
}


