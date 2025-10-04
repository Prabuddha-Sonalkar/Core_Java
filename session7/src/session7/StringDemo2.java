package session7;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StringDemo2 {
	
	public static void main(String[] args) throws ParseException {
		System.out.println(new java.util.Date());
		
		Date d=new Date();
		
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
		String s=sdf.format(d);
		System.out.println(s);
		
		Date d1=sdf.parse(s);
		System.out.println(d1);
		
		
	}

}
