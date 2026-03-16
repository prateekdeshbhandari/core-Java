class Universe {
	int universeId;
	String universeName;
	String galaxyType;
	double ageInBillionYears;
	boolean isExpanding;
	Earth earth;
	public void getUniverseDetails() {
		System.out.println("Universe Details:");
		System.out.println("UniverseId: " + universeId);
		System.out.println("UniverseName: " + universeName);
		System.out.println("GalaxyType: " + galaxyType);
		System.out.println("AgeInBillionYears: " + ageInBillionYears);
		System.out.println("IsExpanding: " + isExpanding);
		this.earth.getEarthDetails();
		System.out.println("----------------");
	}
}