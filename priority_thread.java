class priority_thread extends Thread{
	public void run(){
		System.out.println(Thread.currentThread());
		for(int i = 0; i<=5; i++){
			System.out.println(i);
			try{
				Thread.sleep(1000);
			}catch(Exception e){
				System.out.println(e);
			}
		}
	}
	public static void main(String[] args){
		priority_thread t1 = new priority_thread();
		priority_thread t2 = new priority_thread();
		priority_thread t3 = new priority_thread();
		System.out.println(t1);
		System.out.println(t1.isDaemon());
		t1.start();
		/*try{
			t1.join();
		}catch(Exception e){
			System.out.println(e);
		}*/
		System.out.println(t2);
		System.out.println(t1.isDaemon());
		t2.setPriority(Thread.MIN_PRIORITY);
		t2.start();
		/*try{
			t2.join();
		}catch(Exception e){
			System.out.println(e);
		}*/
		System.out.println(t3);
		t3.setPriority(Thread.MAX_PRIORITY);
		System.out.println(t1.isDaemon());
		t3.start();
		/*try{
			t3.join();
		}catch(Exception e){
			System.out.println(e);
		}*/
	}
} 