package dic03;

public class AttoriPreferitiTest {

	public static void main(String[] args) 
	{
	AttoriPreferiti	mieiAttori = new AttoriPreferiti();
	
	mieiAttori.elencoAttori.add("Leonardo DiCaprio"); 
	mieiAttori.elencoAttori.add("Robert De Niro");
	mieiAttori.elencoAttori.add("Brad Pitt");
	mieiAttori.elencoAttori.add("Tom Hanks");
	mieiAttori.elencoAttori.add("Angelina Jolie");
	mieiAttori.elencoAttori.add("Tom Ellis");
	
	mieiAttori.stampaElenco();
	
	System.out.println("-------------------------------------------------------------------------");
	
	mieiAttori.elencoAttori.remove(3);
	int recuperoIndice = mieiAttori.elencoAttori.indexOf("Robert De Niro");
	mieiAttori.elencoAttori.add(recuperoIndice, "Tom Hanks");
	
	mieiAttori.stampaElenco();
	}

}
