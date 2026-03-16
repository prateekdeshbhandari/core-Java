class Museum {
	int museumId;
	String museumName;
	String location;
	int totalExhibits;
	double entryFee;
	Diamond diamond;
	public void getMuseumDetails() {
		System.out.println("Museum Details:");
		System.out.println("Museum Id: " + museumId);
		System.out.println("Museum Name: " + museumName);
		System.out.println("Location: " + location);
		System.out.println("Total Exhibits: " + totalExhibits);
		System.out.println("Entry Fee: " + entryFee);
		this.diamond.getDiamondDetails();
		System.out.println("----------------");
	}
}