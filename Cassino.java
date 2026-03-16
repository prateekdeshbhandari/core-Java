class Cassino {
	int cassinoId;
	String cassinoName;
	String gameType;
	int tables;
	boolean isVIP;
	public void getCassinoDetails() {
		System.out.println("Cassino Id: " + cassinoId);
		System.out.println("Cassino Name: " + cassinoName);
		System.out.println("Game Type: " + gameType);
		System.out.println("Tables: " + tables);
		System.out.println("VIP: " + isVIP);
	}
}