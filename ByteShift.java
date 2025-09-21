class ByteShift 
{
	public static void main(String args[]) 
	{
		byte a = 3, b;
		int i;
		i = a << 1;
		b = (byte) (a << 2);
		System.out.println("Original value of a: " + a);
		System.out.println("i and b: " + i + " " + b);
	}
}