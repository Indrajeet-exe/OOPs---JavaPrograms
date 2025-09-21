class function_class{
	public void first_function() throws Exception{
		int a=10,b=0,c=0;
		c=a/b;
		System.out.println(c);
	}
	public void second_function() throws Exception{
		int arr[] = new int[2];
		arr[3]=34;
	}
}
class exception_class{
	public static void main(String[] args){
		function_class fc[] = new function_class[5];
		try{
			fc[0].first_function();
			fc[0].second_function();
		}
		catch(Exception e){
			System.out.println(e);
		}
	} 
}