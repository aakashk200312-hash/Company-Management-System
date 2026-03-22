import java.util.Scanner;
import java.util.ArrayList;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


public class SearchCompany {
	
	private static final Logger logger = LogManager.getLogger(SearchCompany.class);

	  
	public static void search() {
		
		long start = System.currentTimeMillis();
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Company> list = ReadFile.readData();
		
		System.out.println("Enter Company");
		String name = sc.nextLine();
		
		boolean found = false;
		
		for(Company c : list) {
			 if( c.getName().toLowerCase().contains(name.toLowerCase())) {
				 System.out.println(
						 "Found :" + c.getName() +
						 " | " + c.getRating() +
						 " | " + c.getLocation()
						 );
				 
				 
				 found = true;
			 }
		}
		
		if(!found) {
			logger.warn("Company not found");
		}
		

        long end=System.currentTimeMillis();

        logger.info("Time: "+(end-start)+" ms");
	}

}
