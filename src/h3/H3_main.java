package h3;

public class H3_main {

	public static void main(String[] args) {
		
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istVoll = true;
		
		while (max != fix && wartend > 0)
		{
			
			fix ++;
			wartend --;
			
		}
		if (max == fix)
		{
			
			istVoll = true;
			
		}
		else
		{
			
			istVoll = false;
			
		}
		
	
	}

}
