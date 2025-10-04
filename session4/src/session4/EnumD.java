package session4;

public class EnumD {
	
	enum Coffee{SMALL(30),MEDIUM(45),RAINY(60);
		
	private int price;
	private Coffee(int price)
	{
		this.price=price;
	}
	
	public int getPrice()
	{
		return price;
	}
	
	};
	
	public static void main(String... args)
	{
		Coffee c=Coffee.MEDIUM;
		System.out.println(c);
		System.out.println("---------------->");
		System.out.println(c+" RS "+c.getPrice());
	}

}
