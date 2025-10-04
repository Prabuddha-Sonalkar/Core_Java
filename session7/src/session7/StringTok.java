package session7;

import java.util.StringTokenizer;

public class StringTok {
	
	public static void main(String[] args) {
		
		StringTokenizer st=new StringTokenizer("My name is PS");
		while(st.hasMoreElements())
		{
			String s=st.nextToken();
			System.out.println(s);
		}
	}

}
