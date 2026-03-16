class Service {
	int serviceId;
	String serviceName;
	String category;
	double price;
	int durationMinutes;
	public void getServiceDetails() {
		System.out.println("ServiceId: " + serviceId);
		System.out.println("ServiceName: " + serviceName);
		System.out.println("Category: " + category);
		System.out.println("Price: " + price);
		System.out.println("DurationMinutes: " + durationMinutes);
	}
}