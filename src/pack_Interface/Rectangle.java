package pack_Interface;

public class Rectangle extends Shape{
    public Rectangle(double l,double b){
        length=l;
        breath=b;
    }
    @Override
    public double area(){
        double area=length*breath;
        return area;
    }
}
