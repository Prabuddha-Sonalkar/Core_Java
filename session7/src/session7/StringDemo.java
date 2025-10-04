package session7;

public class StringDemo {
	
	public static void main(String[] args) {
		
		String str1="Infoway";
		String str3="Infoway";
		String str2=new String(" Infoway");
		
		System.out.println(str1 == str3);//SCP
		
		System.out.println(str1==str2);
		
		str1=str1.concat(" Tech");
		
		System.out.println(str1);
		
		System.out.println("----------");
		
		System.out.println(str1.equals(str2));
		
		System.out.println(str1.length());
		
		System.out.println("----------");
		
		System.out.println(str2.charAt(4));
				
		System.out.println("----------");
		
		String s1="A";
		String s2="a";
		String s3="A";
		
		System.out.println(s1.compareTo(s3));
		System.out.println(str1.substring(1,4));
		
		System.out.println("----------");
		
		System.out.println(str2);
		System.out.println(str2.trim());
		
		System.out.println("----------");
		double d=3.14562564;
		String s=String.format("%.2f",d);
		System.out.println("S= "+s);
		
		System.out.println("----------");
		
		String str4="abc";
		
		System.out.println(str4.isBlank());
		
		System.out.println(str4.replace('a', 'c'));
		
		
		
		
		
		
		
			
		
		
	}

}
