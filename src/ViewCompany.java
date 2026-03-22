import java.util.ArrayList;

public class ViewCompany {
	public static void view() {
		
		long start = System.currentTimeMillis();
		
		ArrayList<Company> list = ReadFile.readData();
		
		System.out.println("Name | Rating | Reviews | Type | Location | Employees");
		System.out.println("-----------------------------------------------------");
		
		for(int i = 0; i < list.size(); i++) {
		
		Company c = list.get(i);
			
		    System.out.println(
		        c.getName() + " | " +
		        c.getRating() + " | " +
		        c.getReview() + " | " +
		        c.getType() + " | " +
		        c.getLocation() + " | " +
		        c.getEmployees()
		        );
			
			
		}
		
		long end = System.currentTimeMillis();
		
		System.out.println("Time: " + (end-start) + "ms");
	}

}
