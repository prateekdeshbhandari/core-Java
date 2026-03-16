class Application {
	int appId;
	String appName;
	String category;
	double rating;
	boolean isFree;
	public void getApplicationDetails() {
		System.out.println("App Id: " + appId);
		System.out.println("App Name: " + appName);
		System.out.println("Category: " + category);
		System.out.println("Rating: " + rating);
		System.out.println("Free: " + isFree);
	}
}
