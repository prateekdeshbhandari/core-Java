class Hardware{

	int hardwareId;
	String hardwareName;
	String brand;
	double price;
	boolean isInternal;

	public void getHardwareDetails(){
		System.out.println("Hardware Id: "+hardwareId);
		System.out.println("Hardware Name: "+hardwareName);
		System.out.println("Brand: "+brand);
		System.out.println("Price: "+price);
		System.out.println("Internal: "+isInternal);
	}
}