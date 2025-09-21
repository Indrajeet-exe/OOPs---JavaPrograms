class Daemon_Thread extends Thread
{
	public static void main(String[] aa)
	{
		Thread t1=new Thread("Thread One");
		Thread t2=new Thread("Thread Two");
		
		t1.start();
		t2.setDaemon(true);
		System.out.println(t1.isDaemon());
		t2.start();
		
		System.out.println(t2.isDaemon());
	}
	public void run(){
		System.out.println("run() is invoked automatically");
	}	
}