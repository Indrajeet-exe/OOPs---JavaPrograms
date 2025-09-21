class Account
{   

    synchronized public void getBalance()
    {
        for (int i = 0; i < 3; i++)
        {
            System.out.println(i);
            try
            {
                Thread.sleep(100);
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        }
    }
}

class Balance extends Thread
{
  
    Account ac;

    Balance(Account ac)
    {
        this.ac = ac;
    }


    public void run()
    {
        ac.getBalance();
    }
}

public class Synchronized_Demo
{
    public static void main(String[] args)
    {
      
  
        Account obj = new Account();
      
  
        Balance t1 = new Balance(obj);
        Balance t2 = new Balance(obj);

        t1.start();
        t2.start();
    }
}