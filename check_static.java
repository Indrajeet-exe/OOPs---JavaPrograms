class demo{
	static int a;
	int b;
	static void message(){
		System.out.println("Hello static");
	}
	void welcome(){
		a = 20;
		System.out.println("Hello non static");
	}
}
class check_static{
	public static void main(String[] a){
		demo d = new demo();
		//demo.a = 10;
		d.b = 20;
		System.out.println(demo.a + " " + d.b);
		demo.message();
		d.welcome();
		//demo d = new demo();
		//demo.a = 10;
		//demo.b = 20;
		//System.out.println(demo.a + " " + demo.b);
		//demo.message();
		//.welcome();
	}
}