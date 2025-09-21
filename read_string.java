import java.io.*;

class read_string{
	public static void main(String[] args){
			File f;
			FileReader fr;
			String name;
			try{
				f = new File("C:\\Indrajeet Sharma\\Coding Projects\\OOPs - JavaPrograms\\myFile.txt");
				fr = new FileReader(f);
				name = fr.readLine();
				System.out.println(name);
			}
			catch(Exception e){
				System.out.println(e);
			}
	}
}