package pack_ThreadDemo;

public class ClassTwo extends Thread{
    public void run()
    {
        try
        {
            for(int i = 1; i<=10; i++)
            {
                System.out.println("ClassTwo cnt =  " + i);
            }

            System.out.println("ClassTwo Exit");
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
        }

    }
}


