import java.util.Scanner;
class fib_series{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n_terms,a=0,b=1,c;
		System.out.println("Enter How many Terms:");
		n_terms = sc.nextInt();
		if(n_terms >= 1)
		{
			//System.out.print(a+"\t"+b+"\t");
			//for(int i=0; i<n_terms; i++)
			//{
				
				if(n_terms == 1)
				{
					System.out.print(a + "\t");
				}
				else
				{
					if(n_terms == 2)
					{
						System.out.print(a + "\t" + b + "\t");
					}
					else
					{
						
						System.out.print(a + "\t" + b + "\t");
						for(int i=2; i<n_terms; i++)
						{
							c = a + b;
							System.out.print(c + "\t");
							a = b;
							b = c;
						}
					}
				}
			//}
		}
		else{
			System.out.println("Please Enter valid Terms!");
		}
	}
}