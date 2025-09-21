import java.io.*;
class Read_Data{
	public static void main(String[] a){
		//File f;
		FileInputStream fi;
		int v;
		try{
			//f = new File("C:\\Indrajeet Sharma\\Coding Projects\\OOPs - JavaPrograms\\myFile.txt");
			fi = new FileInputStream("C:\\Indrajeet Sharma\\Coding Projects\\OOPs - JavaPrograms\\myFile.txt");
		while((v = fi.read()) != -1){
				System.out.print((char)v);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}