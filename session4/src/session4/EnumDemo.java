package session4;

public class EnumDemo {
	
	enum Seasons{WINTER,SUMMER,RAINY}
	
	public static void main(String... args)
	{
		Seasons s=Seasons.WINTER;
		System.out.println(s);
		System.out.println("-----------------");
		
		for(Seasons i : Seasons.values())
		{
			System.out.println(i+" "+i.ordinal());
		}
	}

}
