import java.io.FileWriter;
import java.util.ArrayList;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


public class WriteFile {
	private static final Logger logger = LogManager.getLogger(WriteFile.class);

	  

    public static void writeData(ArrayList<Company> list) {

        try {

            FileWriter fw = new FileWriter("C:/Users/hp/Downloads/companies_data.csv", false);
  
            for(Company c: list) {
                fw.append(
                        c.getName() + "," +
                        c.getRating() + "," +
                        c.getReview() + "," +
                        c.getType() + "," +
                        c.getLocation() + "," +
                        c.getEmployees() + "\n"
                );
            
            }
            logger.info("Data written successfully");
            

            fw.close();

        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }
}