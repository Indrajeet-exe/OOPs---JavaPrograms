class odd_number{
	public static void main(String[] args){
		int sum = 0;
		for(int i=3;i<=500;i++){
			if(i%2!=0){
				System.out.println(i);
				sum = sum + i;
			}
		}
		System.out.println("The sum of all odd number between 3 to 500 is = " + sum);
	}
}