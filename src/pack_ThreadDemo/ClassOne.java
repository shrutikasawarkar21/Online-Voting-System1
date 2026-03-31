package pack_ThreadDemo;

public class ClassOne extends Thread{
    public void run()
    {
        try
        {
            for(int i = 1; i<=10; i++)
            {
                System.out.println("ClassOne cnt =  " + i);
                Thread.sleep(1000);


            }

            System.out.println("ClassOne Exit");
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
        }

    }
}



