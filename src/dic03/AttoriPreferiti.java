package dic03;

import java.util.ArrayList;

public class AttoriPreferiti 
{
	public ArrayList<String> elencoAttori = new ArrayList<String>();
	
	public void stampaElenco()
	{
		for (int i = 0; i < elencoAttori.size(); i++) 
		{
			System.out.println("* " + elencoAttori.get(i));
		}
	}
}
