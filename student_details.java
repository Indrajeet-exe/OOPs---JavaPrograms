import java.util.Scanner;

class student_details{
	public static void main(String agrs[]){
		Scanner sc = new Scanner(System.in);
		int stu_rollno,stu_age;
		String stu_name,stu_address,stu_phone;
		System.out.println("Enter Student Details:");
		System.out.println("Enter Student Rollno:");
		stu_rollno = sc.nextInt();
		System.out.println("Enter Student Name:");
		stu_name = sc.next();
		System.out.println("Enter Student Age:");
		stu_age = sc.nextInt();
		System.out.println("Enter Student PhoneNo:");
		stu_phone = sc.next();
		System.out.println("Enter Student Address:");
		stu_address = sc.next();
		System.out.println("Entered Student Details Are:");
		System.out.println("Enter Student Rollno:"+ stu_rollno);
		System.out.println("Enter Student Name"+ stu_name);
		System.out.println("Enter Student Age:" + stu_age);
		System.out.println("Enter Student PhoneNo:" + stu_phone);
		System.out.println("Enter Student Address:" + stu_address);
	}
}