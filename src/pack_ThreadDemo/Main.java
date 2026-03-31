package pack_ThreadDemo;

public class Main {
    public static void main(String[] args)
    {
        try
        {
            ClassOne objone = new ClassOne();
            ClassTwo objtwo = new ClassTwo();

            objone.start();
            objtwo.start();


            objone.join();
            objtwo.join();


            System.out.println("Main thread Exit");
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
        }

    }

}

