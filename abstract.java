abstract class employee{
	public abstract void display();
}
class manager extends employee{
	public void display(){
		System.out.println("Hello");
	}
}
class abstract_class{
	public static void main(String a[]){
		manager m = new manager();
		m.display();
	}
}