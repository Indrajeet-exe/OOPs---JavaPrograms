import java.io.*;

class ImageCopy{
	
	public static void main(String[] args){
	
		FileReader fr;
		FileWriter wr;
		BufferedWriter br1;
		BufferedReader br;
		String[] arr= new String[100];
		int v;
		try{
			fr=new FileReader("1.jpg");
			wr=new  FileWriter("2.jpg");
			br=new BufferedReader(fr);
			br1=new BufferedWriter(wr);
			while((v=fr.read())!=-1){
				wr.write((char)v);
			}
			System.out.print("Program exectuted");
			br1.close();
		}
		catch(Exception e){
			System.out.print(e);	
		}
	}
}