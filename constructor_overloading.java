class demo{
	public demo(){
		System.out.println("Hello Constructor");
	}
	public demo(int num){
		System.out.println("Constructor with an argument");
	}
	public demo(String name){
		System.out.println("Constructor with an differnt type of argument");
	}
	public demo(int num ,String name){
		System.out.println("Constructor with two differnt type of argument int and string");
	}
	public demo(String name, int num){
		System.out.println("Constructor with two differnt type of argument string and int");
	}
}
class main_class{
	public static void main(String[] args){
		demo d1 = new demo();
		demo d2 = new demo(2);
		demo d3 = new demo("Hello");
		demo d4 = new demo(3,"A");
		demo d5 = new demo("A",4);
	}
}