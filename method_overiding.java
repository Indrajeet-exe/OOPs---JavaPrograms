class parent_class{
	public void display(){
		System.out.println("Parent Class");
	}
}
class child_class extends parent_class{
	public void display(){
		System.out.println("Child Class");
	}
}
class method_overiding{
	public static void main(String args[]){
		child_class c = new child_class();
		c.display();
	}
}