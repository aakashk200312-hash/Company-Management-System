import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			System.out.println("1. Add Company");
			System.out.println("2. View Company");
			System.out.println("3. Search Company");
			System.out.println("4. Delete Company");
			System.out.println("5 EXIT");
			
			int choice= sc.nextInt();
			
			switch(choice) {
			
			case 1: 
				AddCompany.add();
				break;
				
			case 2:
				ViewCompany.view();
				break;
				
			case 3:
				SearchCompany.search();
				break;
				
			case 4: 
				DeleteCompany.delete();
				break;
				
			case 5:
				System.exit(0);
				
				
			
			}
		}
	}

}
