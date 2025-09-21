class Priority_Demo extends Thread{
	public synchronized void run(){
		System.out.println(Thread.currentThread());
		for(int i=0;i<=5;i++)
		{
			try{
				Thread.sleep(700);
				System.out.println(i);
			}catch(Exception ee){}
		}
	}
	public static void main(String[] aa){
		Priority_Demo pd1=new Priority_Demo();
		Priority_Demo pd2=new Priority_Demo();
		Priority_Demo pd3=new Priority_Demo();
		pd1.start();
		try{
			pd1.join();
		}catch(Exception e){}
		pd2.setPriority(Thread.MIN_PRIORITY);
		pd2.start();
		try{
			pd2.join();
		}catch(Exception e){}
		pd3.setPriority(Thread.MAX_PRIORITY);
		pd3.start();
		try{
			pd3.join();
		}catch(Exception e){}
	}
}
