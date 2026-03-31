package compo1;

import java.util.Scanner;

public class Customer {
    Scanner sc = new Scanner(System.in);
    private String name, address, gender;
    private int age;

    public void readCustomerDetails() {
        System.out.println("Enter name of the Customer : ");
        name = sc.next();
        System.out.println("Enter Address : ");
        address = sc.next();
        System.out.println("Gender : ");
        gender = sc.next();
        System.out.println("Enter age of the customer : ");
        age = sc.nextInt();
    }

    public void showCustomerDetails() {

        System.out.println("Name is : " + name);
        System.out.println("Address is : " + address);
        System.out.println("Gender is : " + gender);
        System.out.println("Age is : " + age);
    }
}
