class Movie {
	int movieId;
	String movieName;
	String genre;
	double boxOffice;
	boolean isBlockbuster;
	public void getMovieDetails() {
		System.out.println("MovieId: " + movieId);
		System.out.println("MovieName: " + movieName);
		System.out.println("Genre: " + genre);
		System.out.println("BoxOffice: " + boxOffice);
		System.out.println("IsBlockbuster: " + isBlockbuster);
	}
}