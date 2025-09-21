class student{
	public void display(){
		System.out.println("Method with Zero Argument");
	}
	public void display(int num){
		System.out.println("Method with an integer Argument");
	}
	public void display(String name){
		System.out.println("Method with an String Argument");
	}
	public void display(int num, String name){
		System.out.println("Method with two Argument num and String");
	}
	public void display(String name , int num){
		System.out.println("Method with two Argument String and num");
	}	
}

class method_overloading{
	public static void main(String[] args){
		student st = new student();
		st.display();
		st.display(1);
		st.display("Hello");
		st.display(2,"Indrajeet");
		st.display("Indrajeet",2);
	}
}