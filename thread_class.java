class thread_class extends Thread{
	public void run(){
		for(int i = 0;i<=5;i++){
			System.out.println(i);
			try{
				Thread.sleep(1000);
		}catch(Exception e){
			System.out.println(e);
		}
		}
	}
	public static void main(String[] args){
		thread_class t1 = new thread_class();
		thread_class t2 = new thread_class();
		thread_class t3 = new thread_class();
		t1.start();
		t2.start();
		t3.start();
		System.out.println(Thread.currentThread());
		try{
			System.out.println(t3.getName());
		}catch(Exception e){
			System.out.println(e);
		}
	}
}