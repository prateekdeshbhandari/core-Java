class VVPuram {
	int vvpuramId;
	String streetName;
	String city;
	int totalStalls;
	boolean isOpenAtNight;
	FoodStreet foodStreet;
	public void getVVPuramDetails() {
		System.out.println("VVPuram Details:");
		System.out.println("VvpuramId: " + vvpuramId);
		System.out.println("StreetName: " + streetName);
		System.out.println("City: " + city);
		System.out.println("TotalStalls: " + totalStalls);
		System.out.println("IsOpenAtNight: " + isOpenAtNight);
		this.foodStreet.getFoodStreetDetails();
		System.out.println("----------------");
	}
}