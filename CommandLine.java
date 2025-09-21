class CommandLine 
{
	public static void main(String args[]) 
	{
		int a[] = new int[args.length];
		int sum=0;
		for(int i=0; i<args.length; i++)
		{
			a[i] = Integer.parseInt(args[i]);
			System.out.println("args[" + i + "]: " + args[i]);
		}
		for(int i=0; i<args.length; i++)
		sum=sum+a[i];
		System.out.println("Sum of the arguments = "+sum);
	}
}