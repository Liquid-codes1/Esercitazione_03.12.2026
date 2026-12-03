package dic03;

public class Vacanze 
{
	public int[] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze()
	{
		giorniVacanze = new int[7]; //lo creo
		
		//e lo popolo.
		
		giorniVacanze[0] = 10;
		giorniVacanze[1] = 15;
		giorniVacanze[2] = 15;
		giorniVacanze[3] = 15;
		giorniVacanze[4] = 20;
		giorniVacanze[5] = 20;
		giorniVacanze[6] = 25;
	}
	
	public void mostraGiorniVacanze()
	{
		/*if (anniDiServizio < 0) 
		{
			System.out.println("Valore inserito errato");
		} else if (anniDiServizio < 1)
		{
			System.out.println(giorniVacanze[0]);
		} else if (anniDiServizio <= 3)
		{
			System.out.println(giorniVacanze[1]);
		} else if (anniDiServizio <= 5)
		{
			System.out.println(giorniVacanze[2]);
		} else 
		{
			System.out.println(giorniVacanze[3]);
		}*/

		if (anniDiServizio < 0)
		{
			System.out.println("Valore inserito errato");
			
		} else if (anniDiServizio > 5)
		{
			System.out.println(giorniVacanze[6]);
		} else
		{
	
				System.out.println(giorniVacanze[anniDiServizio]);
		}

	}
}
