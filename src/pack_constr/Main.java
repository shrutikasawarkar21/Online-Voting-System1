package pack_constr;

public class Main {
    public static void main(String[] args) {
        Box b1=new Box();
        Box b2=new Box(2);
        Box b3=new Box(2,4,5);

        System.out.println("Volume of empty box1:"+  b1.getVolume());
        System.out.println("Volume of box2:"+ b2.getVolume());
        System.out.println("Volume of box3:"+b3.getVolume());


    }
}
