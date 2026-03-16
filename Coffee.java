class Coffee {
	int coffeeId;
	String coffeeName;
	String type;
	double price;
	boolean isHot;
	public void getCoffeeDetails() {
		System.out.println("CoffeeId: " + coffeeId);
		System.out.println("CoffeeName: " + coffeeName);
		System.out.println("Type: " + type);
		System.out.println("Price: " + price);
		System.out.println("IsHot: " + isHot);
	}
}