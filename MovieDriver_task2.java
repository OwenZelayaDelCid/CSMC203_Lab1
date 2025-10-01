import java.util.Scanner;
public class MovieDriver_task2{
	/*Create a new object of type Scanner that reads from the keyboard
Create a new movie object
Prompt the user to enter the title of a movie 
Read in the line that the user types
Set the title in the movie object
Prompt the user to enter the movie’s rating
Read in the line that the user types
Set the rating in the movie object
Prompt the user to enter the number of tickets sold at a (unnamed) theater
Read in the integer that the user types
Set the number of tickets sold in the movie object
Print out the information using the movie’s toString method
*/

	public static void main(String[] args) {
		String continueResponse = " ";
		Scanner keyboard= new Scanner(System.in);
		do {
			
			Movie movie= new Movie();
			
			System.out.print("Enter the title of the movie: ");
			String title =keyboard.nextLine();
			
			movie.setTitle(title);
			
			System.out.println("Enter the movie's rating: ");
			String rating=keyboard.nextLine();
			
			movie.setRating(rating);
			
			System.out.print("Enter the number of tickets sold: ");
			int ticketsSold= keyboard.nextInt();
			
			movie.setSoldTickets(ticketsSold);
			
			keyboard.nextLine();
			
			System.out.println(movie.toString());
			
			System.out.println("Do you want to enter another movie? yes/no: ");
			continueResponse = keyboard.nextLine();
			
		}while(continueResponse.equalsIgnoreCase("yes"));{
			System.out.println("goodbye");
			
			keyboard.close();
		}
	}
}

