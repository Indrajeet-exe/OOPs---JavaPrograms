import java.util.Scanner;

class student_records{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int rollNo[] = new int[5];
		String name[] = new String[5];
		int mobileNo[] = new int[5];
		String address[] = new String[5];
		System.out.println("=====Enter Students Records=====");
		for(int i=0;i<5;i++){
			System.out.println("===Enter Records for " +(i+1)+"th Student===");
			System.out.println("Enter RollNo of " +(i+1)+"th Student");
			rollNo[i] = sc.nextInt();
			System.out.println("Enter Name of " +(i+1)+"th Student");
			name[i] = sc.next();
			System.out.println("Enter MobileNo of " +(i+1)+"th Student");
			mobileNo[i] = sc.nextInt();
			System.out.println("Enter address of " +(i+1)+"th Student");
			address[i] = sc.next();
		}
		System.out.println("=====Entered Students Records are=====");
		for(int i=0;i<5;i++){
			System.out.println("===Student Details of "+(i+1)+"th Student===");
			System.out.println("RollNo = " + rollNo[i]);
			System.out.println("Name = " + name[i]);
			System.out.println("MobileNo = " + mobileNo[i]);
			System.out.println("Address = " + address[i]);
		}
	}
}