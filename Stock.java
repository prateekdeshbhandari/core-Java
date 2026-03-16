class Stock {
	int stockId;
	String companyName;
	String sector;
	double currentPrice;
	double percentChange;
	public void getStockDetails() {
		System.out.println("StockId: " + stockId);
		System.out.println("CompanyName: " + companyName);
		System.out.println("Sector: " + sector);
		System.out.println("CurrentPrice: " + currentPrice);
		System.out.println("PercentChange: " + percentChange);
	}
}