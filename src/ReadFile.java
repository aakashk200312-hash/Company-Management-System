import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class ReadFile {
	private static final Logger logger = LogManager.getLogger(ReadFile.class);


    public static ArrayList<Company> readData() {

        ArrayList<Company> list = new ArrayList<>();

        try {

            File file = new File("C:/Users/hp/Downloads/companies_data.csv");
            Scanner sc = new Scanner(file);
            
            if(sc.hasNextLine()) {
            	sc.nextLine();
            }

            while (sc.hasNextLine()) {

                String line = sc.nextLine();

                String[] data = line.split(",");
                
                try {
                	if(data.length < 7) {
                		
                		continue;
                	}
                

                Company c = new Company(
                        data[1],
                        Double.parseDouble(data[2]),
                        data[3],
                        data[4],
                        data[5],
                        Integer.parseInt(data[6].replaceAll("[^0-9]" , ""))
                );

                list.add(c);
            } catch(Exception e) {
              continue;
            	
            }
            }

            sc.close();

        } catch (Exception e) {
            logger.error(e.getMessage());
        }

        return list;
    }
}