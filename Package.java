class Package {
	int packageId;
	String packageName;
	String destination;
	double price;
	int durationDays;
	public void getPackageDetails() {
		System.out.println("PackageId: " + packageId);
		System.out.println("PackageName: " + packageName);
		System.out.println("Destination: " + destination);
		System.out.println("Price: " + price);
		System.out.println("DurationDays: " + durationDays);
	}
}