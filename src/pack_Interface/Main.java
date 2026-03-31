package pack_Interface;

public class Main {
    public static void main(String[] args) {
        Circle c=new Circle(2);
        double cc=c.area();
        System.out.println("Area of circle is:"+cc);
        Rectangle r=new Rectangle(4,4);
                double rr=r.area();
        System.out.println("Area of rectangle is:"+rr);
    }
}
