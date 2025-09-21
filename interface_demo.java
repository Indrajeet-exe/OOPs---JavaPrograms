package p1;

interface ifc1{
	public void display();
	int a = 900;
	public void show();
}
class parent_class{
	public void disp(){
		System.out.println("Hello");
	}
}
class myclass extends parent_class implements ifc1{
	public void display(){
		//a = 900;
		System.out.println("Hello Display");
	}
	public void disp(){
		System.out.println("Hello Disp()");
	}
	public void show(){
		System.out.println("Hi");
	}
}
class interface_demo{
	public static void main(String[] a){
		myclass my = new myclass();
		my.display();
		my.disp();
		my.show();
	}
}