
public class Addition {

	public int add(int... a)
	{
		int sum=0;
		for(int i:a)
		{
			sum+=i;
		}
		return sum;
	}
	
	public static void main(String... args)
	{
		Addition a =new Addition();
		System.out.println("Addtion="+a.add(1,2));
	}
	
}
