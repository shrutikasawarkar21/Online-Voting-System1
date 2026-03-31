package pack_polymorphism;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Area a=new Area();
        System.out.println("enter your choice 1.rect\n 2.circle\n 3.triangle");
        int choice= sc.nextInt();
        switch(choice) {
            case 1:
                System.out.println("rectangle");
                System.out.println("Enter length and breadth");
                double l= sc.nextDouble();
                double b= sc.nextDouble();
                a.area(l,b);

                break;

            case 2:
                System.out.println("circle");
                System.out.println("Enter the radius:");
                double r= sc.nextDouble();
                a.area(r);

                break;

            case 3:
                System.out.println("Enter base and heigth ");
                float base= sc.nextFloat();
                float h= sc.nextFloat();
                a.area(base,h);

                break;
        }



        }

        }


