package pack_Interface;

public class Circle extends Shape{
    public Circle(double r){
        radius=r;
    }
    @Override
    public double area(){
        double area=3.14*radius*radius;
        return area;
    }
}
