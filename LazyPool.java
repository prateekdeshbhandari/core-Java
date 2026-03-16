class LazyPool {
	int poolId;
	String poolName;
	String type;
	double length;
	boolean isHeated;
	public void getPoolDetails() {
		System.out.println("Pool Id: " + poolId);
		System.out.println("Pool Name: " + poolName);
		System.out.println("Type: " + type);
		System.out.println("Length (m): " + length);
		System.out.println("Heated: " + isHeated);
	}
}