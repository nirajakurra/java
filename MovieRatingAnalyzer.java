import java.util.*;

class Movie {
    String title;
    String genre;
    double rating;
    int year;

    Movie(String title, String genre, double rating, int year) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.year = year;
    }

    void display() {
        System.out.printf("%-20s %-12s %-8.1f %d%n",
                title, genre, rating, year);
    }
}

public class MovieRatingAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Movie> movies = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== ONLINE MOVIE RATING ANALYZER =====");
            System.out.println("1. Add Movie");
            System.out.println("2. Display Movies");
            System.out.println("3. Sort by Rating");
            System.out.println("4. Sort by Year");
            System.out.println("5. Filter by Genre");
            System.out.println("6. Highest Rated Movie in Each Genre");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter movie title: ");
                    String title = sc.next();

                    System.out.print("Enter genre: ");
                    String genre = sc.next();

                    System.out.print("Enter rating (0 to 10): ");
                    double rating = sc.nextDouble();

                    System.out.print("Enter release year: ");
                    int year = sc.nextInt();

                    if (rating < 0 || rating > 10 || year <= 0) {
                        System.out.println("Invalid rating or year.");
                    } else {
                        movies.add(new Movie(title, genre, rating, year));
                        System.out.println("Movie added successfully.");
                    }
                    break;

                case 2:
                    System.out.println("\nTitle                Genre        Rating   Year");
                    for (Movie movie : movies) {
                        movie.display();
                    }
                    break;

                case 3:
                    movies.sort(Comparator.comparingDouble(
                            (Movie movie) -> movie.rating).reversed());

                    System.out.println("Movies sorted by rating:");
                    for (Movie movie : movies) {
                        movie.display();
                    }
                    break;

                case 4:
                    movies.sort(Comparator.comparingInt(movie -> movie.year));

                    System.out.println("Movies sorted by year:");
                    for (Movie movie : movies) {
                        movie.display();
                    }
                    break;

                case 5:
                    System.out.print("Enter genre to search: ");
                    genre = sc.next();
                    boolean found = false;

                    for (Movie movie : movies) {
                        if (movie.genre.equalsIgnoreCase(genre)) {
                            movie.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No movies found in this genre.");
                    }
                    break;

                case 6:
                    Map<String, Movie> bestMovies = new HashMap<>();

                    for (Movie movie : movies) {
                        if (!bestMovies.containsKey(movie.genre)
                                || movie.rating > bestMovies.get(movie.genre).rating) {
                            bestMovies.put(movie.genre, movie);
                        }
                    }

                    System.out.println("Highest-rated movie in each genre:");
                    for (Movie movie : bestMovies.values()) {
                        movie.display();
                    }
                    break;

                case 7:
                    System.out.println("Exiting Movie Rating Analyzer.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        sc.close();
    }
}
