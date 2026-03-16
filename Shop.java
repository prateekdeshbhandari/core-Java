class Shop{

	int shopId;
	String shopName;
	String shopType;
	int employees;
	boolean isOpen;

	public void getShopDetails(){
		System.out.println("Shop Id: "+shopId);
		System.out.println("Shop Name: "+shopName);
		System.out.println("Shop Type: "+shopType);
		System.out.println("Employees: "+employees);
		System.out.println("Open: "+isOpen);
	}
}