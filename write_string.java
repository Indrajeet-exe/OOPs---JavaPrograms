import java.io.*;
class write_string{
	public static void main(String[] args){
		File f;
		FileWriter fw;
		String name = "Indrajeet Sharma ";
		int num = 900;
		float f1 = 24f;
		try{
			f = new File("C:\\Indrajeet Sharma\\Coding Projects\\OOPs - JavaPrograms\\myFile.txt");
			fw = new FileWriter(f);
			fw.write(name);
			fw.write("\n");
			fw.write(String.valueOf(num));
			fw.write(String.valueOf(f1));
			System.out.println(name);
			fw.close();
		}
		catch(Exception e){
			System.out.println(e);
		}
		
	}
}