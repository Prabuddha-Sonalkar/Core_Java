package session7;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutPut {
	
	public static void main(String[] args) throws IOException {
		FileOutputStream fos=null;
		try {
			fos=new FileOutputStream("abc.txt");
			String s="My name is ps";
			byte[] b=s.getBytes();
			fos.write(b);
			System.out.println("Success");
		}catch(Exception e) {
			System.out.println("In Catch"+e);
		}finally {
			System.out.println("Clean up code");
			fos.close();
		}
	}
	

}
