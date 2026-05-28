package blinds;

import java.util.HashMap;

public class Hashmap {
	
	public static void main (String[]args) {
		
		HashMap<String, String> Hema = new HashMap<>();
		
		Hema.put("Na oru Loose", "Yes");
		Hema.put("Na oru Mental", "Yes");
		Hema.put("Na oru paithiyam", "nO");
		
		
		
		System.out.println("situation "+ Hema.get("Na oru loose"));
		
		System.out.println("Situation"+ Hema.containsKey("Na oru paithiyam"));
		
		System.out.println("Situation "+ Hema.size());
		
		for (String karth: Hema.keySet()) {
		System.out.println(karth + ">"+ Hema.get(Hema)); 
		}
		}
	}