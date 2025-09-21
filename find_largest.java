import java.util.Scanner;

class find_largest{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int num1,num2,num3;
		System.out.println("Enter any Three Numbers:");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		num3 = sc.nextInt();
		if(num1>num2 && num1>num3){
			System.out.println("Num1 is greator: "+num1);
		}
		else{
			if(num2>num1 && num2>num3){
				System.out.println("Num2 is greator: "+num2);
			}
			else{
				System.out.println("Num3 is greator: "+num3);
			}
		}
	}
}