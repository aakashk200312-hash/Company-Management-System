import java.util.Scanner;
import java.util.ArrayList;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


public class DeleteCompany {
	private static final Logger logger = LogManager.getLogger(DeleteCompany.class);

	  
	public static void delete() {
		
		long start = System.currentTimeMillis();
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Company> list = ReadFile.readData();
		
		System.out.println("Enter company name");
		String name = sc.nextLine();
		
		boolean removed = list.removeIf(c -> c.getName().equalsIgnoreCase(name));
		
		if(removed) {
			WriteFile.writeData(list);
			logger.info("Company Deleted");
			
		}else {
			logger.warn("Company Not Found");
		}
        

        long end=System.currentTimeMillis();

        logger.info("Time: "+(end-start)+" ms");
		
	}

}
