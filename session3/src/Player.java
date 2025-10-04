
public class Player {
    
	private String playerName;
	private String playerCountry;
	
	public Player()
	{
		//this("Rohit45");
		playerCountry="INDIA";
	}
	
	public Player(String playerName)
	{
		this();
		this.playerName=playerName;
	}
	
	public String toString()
	{
		return "[ playerName= "+playerName+" , "+"playerCountry= "+playerCountry+"]";
	}
	
	public static void main(String... args)
	{
		Player p1=new Player();
		System.out.println(p1);
		
		Player p2=new Player("PS");
		System.out.println(p2);
		
		
	}
	
	
	
    
}
