import java.util.*;

class calculator_using_switch{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int num1,num2,option;
		System.out.println("Enter Two Numbers:");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		System.out.println("Enter 1 for addition\nEnter 2 for Subtarction\nEnter 3 for Multiplication\nEnter 4 for Division\n");
		option = sc.nextInt();
		switch(option){
			case 1:
				System.out.println("Addition : "+ (num1+num2));
				break;
				
			case 2:
				if(num1>num2)
					System.out.println("Subtarction : "+ (num1-num2));
				else
					System.out.println("Subtarction : "+ (num2-num1));
				break;
			
			case 3:
				System.out.println("Multiplication : "+ num1*num2);
				break;
				
			case 4:
				if(num2==0)
					System.out.println("Division is not possible");
				else
					System.out.println("Division : "+ num1/num2);
				break;
				
			default:
				System.out.println("Enter valid Option!!");
		}
	}
}