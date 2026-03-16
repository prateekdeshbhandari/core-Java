class Ipl {
	int iplId;
	String teamName;
	String city;
	String captain;
	int titlesWon;
	Player player;
	public void getIplDetails() {
		System.out.println("IPL Details:");
		System.out.println("IPL Id: " + iplId);
		System.out.println("Team Name: " + teamName);
		System.out.println("City: " + city);
		System.out.println("Captain: " + captain);
		System.out.println("Titles Won: " + titlesWon);
		this.player.getPlayerDetails();
		System.out.println("----------------");
	}
}