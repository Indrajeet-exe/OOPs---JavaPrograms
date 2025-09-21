import java.io.*;
import java.util.Scanner;

class write_data{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		File f;
		FileOutputStream fo;
		int rollno;
		String name;
		System.out.println("Enter Your Roll No");
		rollno = sc.nextInt();
		System.out.println("Enter Your Name");
		name = sc.next();
		byte rollno_byte = (byte) rollno;
		byte[] name_byte = name.getBytes();
		try{
			f = new File("C:\\Indrajeet Sharma\\Coding Projects\\OOPs - JavaPrograms\\myFile.txt");
			fo = new FileOutputStream(f,true);
			if(f.createNewFile()){
				System.out.println("New File is Created");
				fo.write(rollno_byte);
				fo.write(name_byte);				
			}
			else{
				System.out.println("File is Already Exits");
				fo.write(rollno_byte);
				fo.write(name_byte);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}