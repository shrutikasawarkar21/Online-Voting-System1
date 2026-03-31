package pack_polymorphism;

public class Area {
    public void area(double length,double breadth){
        double result=length * breadth;
        System.out.println(result);
     }
    public void area(double radius) {
        double result = 3.14 * radius * radius;
        System.out.println(result);
    }
    public void area(float base,float height){
       float result=base * height;
        System.out.println(result);
    }
}
