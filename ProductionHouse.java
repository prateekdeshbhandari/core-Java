class ProductionHouse {
	int houseId;
	String houseName;
	String country;
	int moviesProduced;
	double totalRevenue;
	Movie movie;
	public void getProductionHouseDetails() {
		System.out.println("ProductionHouse Details:");
		System.out.println("HouseId: " + houseId);
		System.out.println("HouseName: " + houseName);
		System.out.println("Country: " + country);
		System.out.println("MoviesProduced: " + moviesProduced);
		System.out.println("TotalRevenue: " + totalRevenue);
		this.movie.getMovieDetails();
		System.out.println("----------------");
	}
}