import java.util.*;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


public class AddCompany {
	
	private static final Logger logger = LogManager.getLogger(AddCompany.class);

    public static void add(){
    	

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Name");
        String name=sc.nextLine();

        System.out.println("Enter Rating");
        double rating=sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter Review");
        String review = sc.nextLine();

        System.out.println("Enter Type");
        String type=sc.nextLine();

        System.out.println("Enter Location");
        String loc=sc.nextLine();

        System.out.println("Enter Employees");
        int employees =sc.nextInt();
        sc.nextLine();
        
        long start=System.currentTimeMillis();

        Company c=new Company(name,rating,review,type,loc,employees);
        
        ArrayList<Company> list = ReadFile.readData();
        if(list == null) {
        	list = new ArrayList<>();
        }
        list.add(c);

        WriteFile.writeData(list);

        long end=System.currentTimeMillis();

        logger.info("Company Added");
        logger.info("Time: "+(end-start)+" ms");
    }
}