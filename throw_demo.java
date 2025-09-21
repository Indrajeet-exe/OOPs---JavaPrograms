class throw_demo
{
	public void display()
	{
		int a=100,b=10,c=0;
		c=a/b;
		System.out.println("hello"+"\t"+c);
		throw  new ArithmeticException("Arithmetic Exception");
	}
	public void disp()
	{
		int a[]=new int[5];
		a[6]=90;

		System.out.println(a[6]);
		throw  new ArrayIndexOutOfBoundsException("Array index  Exception");
	}
	public static void main(String[] aa)
	{
		throw_demo th=new throw_demo();
		try
		{
			th.display();
			th.disp();
		}catch(Exception e)
		{	
			System.out.println("Exception in display");
		}
	}

}