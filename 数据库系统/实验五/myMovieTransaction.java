import java.util.*;
import java.io.*;
import java.text.*;
import java.sql.*;

    /**
	 * author:lvhaolin
	 *
	 */

public class MovieTransaction {
	/**
	 * main method.
	 *
	 */
	public static void main(String[] args) {
		String[] movienames = new String[10];
		String[] movietimes = new String[10];
		String sqlquery = null;
		String moviename = null;
		String movietime = null;
		ResultSet rset = null;
		Connection conn = null;
		Statement stmt = null;
		BufferedReader keyIn = null;
		String url = "jdbc:postgresql:movie";
		String username = "vince";
		String password = "";
		int position = 0, choice, movie_id, numseats, availableseats;

		try {
			// Create a BufferedReader to read input from the keyboard.
			keyIn = new BufferedReader(new InputStreamReader(System.in));

			// Load the PostgreSQL JDBC driver
			Class.forName("org.postgresql.Driver");

			// Create a connection to the database.
			conn = DriverManager.getConnection(url, username, password);
			conn.setAutoCommit(false); // Disable auto-commit

			// Create a statement object.
			stmt = conn.createStatement();

			// Begin a new transaction.
			System.out.println("Welcome to the movie theater!");

			// Query the titles currently playing.
			String SQLQuery = "SELECT DISTINCT title FROM movie";
			rset = stmt.executeQuery(SQLQuery);
			while (rset.next()) {
				movienames[rset.getRow()] = rset.getString("title");
				System.out.println(rset.getRow() + ": " + rset.getString("title"));
			}

			// Ask the user what movie he wants to see.
			System.out.print("Enter the number of the movie you want to see:");
			choice = Integer.parseInt(keyIn.readLine());
			moviename = movienames[choice];

			// Query the id for this movie.
			sqlquery = "SELECT movie_id FROM movie WHERE title = '" + moviename + "'";
			rset = stmt.executeQuery(sqlquery);
			rset.next();
			movie_id = rset.getInt("movie_id");

			// Query the available times for the chosen movie.
			sqlquery = "SELECT DISTINCT movie_time FROM showing WHERE movie_id = " + movie_id;
			rset = stmt.executeQuery(sqlquery);
			while (rset.next()) {
				movietimes[rset.getRow()] = rset.getString("movie_time");
				System.out.println(rset.getRow() + ": " + rset.getString("movie_time"));
			}

			// Ask the user what showing he wants to see.
			System.out.println("Enter the number of the time you want to see: ");
			choice = Integer.parseInt(keyIn.readLine());
			movietime = movietimes[choice];

			// Ask the user how many seats he wants.
			System.out.println("Please enter the number of seats that you want to buy: ");
			numseats = Integer.parseInt(keyIn.readLine());

			// Query the database for the number of available standard seats.
			sqlquery = "SELECT available_standard_seats FROM showing WHERE movie_id = " + movie_id + " FOR UPDATE";
			rset = stmt.executeQuery(sqlquery);
			rset.next();
			availableseats = rset.getInt("available_standard_seats");

			if (availableseats < numseats) {
				System.out.println("We are sorry, there are not that many seats available for this showing!");
				System.out.println("Please try again!");
				conn.rollback(); // Rollback the transaction
				conn.close();
				System.exit(0);
			} else {
				// If there are enough available seats, update the database for the reservation.
				sqlquery = "UPDATE showing SET available_standard_seats = " + (availableseats - numseats)
						+ " WHERE movie_id = " + movie_id + " AND movie_time = '" + movietime + "'";
				stmt.executeUpdate(sqlquery);
				conn.commit(); // Commit the transaction
				System.out.println("Your tickets have now been purchased, enjoy the show!");
				conn.close();
			}
		} catch (SQLException e) {
			System.out.println("An exception has occured!");
			e.printStackTrace();
			try {
				conn.rollback(); // Rollback the transaction
				conn.close();
			} catch (Exception exception) {
				exception.printStackTrace();
			}
			System.out.println("Transaction has been rolled back!");
		} catch (Exception e) {
			System.out.println("A non-database error has occured!");
			try {
				conn.rollback(); // Rollback the transaction
				conn.close();
			} catch (Exception exception) {
				exception.printStackTrace();
			}
			System.out.println("Transaction has been rolled back!");
			e.printStackTrace();
		}
	}
}
