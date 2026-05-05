import java.util.Scanner;
public class MovieDriver {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		
		String nameOfMovie="", rating="";
		String answer ="";
		int ticketsSold;
	do { 
	Movie movie = new Movie();
	System.out.println("Please enter the title of a movie");
	nameOfMovie=scan.nextLine();
	movie.setTitle(nameOfMovie);
	
	System.out.println("Please enter the rating of the movie");
	rating=scan.nextLine();
	movie.setRating(rating);
	
	System.out.println("Please enter the numbers of tickets sold for this movie");
	ticketsSold=scan.nextInt();
	
	movie.setSoldTickets(ticketsSold);
	
	scan.nextLine();
	System.out.println(movie.toString());
	

	System.out.println("Do you want to enter another? (y or n)");
	answer=scan.nextLine();
	while (!(answer.equalsIgnoreCase("Y")|| answer.equalsIgnoreCase("N")))
	{System.out.println("Please enter a valid input");
	answer=scan.nextLine();}
	 if(answer.equalsIgnoreCase("N")) {
	System.out.println("Goodbye");}
	
	}while (answer.equalsIgnoreCase("Y"));
	

	scan.close();
	
			
		
System.exit(0);
	}

}
