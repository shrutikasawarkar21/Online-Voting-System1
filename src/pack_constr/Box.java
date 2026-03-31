package pack_constr;

public class Box {
    private double width,height,length;
    public Box()
    {
        width=0;
        height=0;
        length=0;
    }
    public Box(double a)
    {
        width=a;
        height=0;
        length=0;
    }
    public Box(double a,double b,double c){
        width=a;
        height=b;
        length=c;

    }
    public double getVolume(){
        return width * height * length;
    }
}
