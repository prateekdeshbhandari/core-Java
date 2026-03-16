class Policy {
	int policyId;
	String policyName;
	String sector;
	double budget;
	boolean isActive;
	public void getPolicyDetails() {
		System.out.println("PolicyId: " + policyId);
		System.out.println("PolicyName: " + policyName);
		System.out.println("Sector: " + sector);
		System.out.println("Budget: " + budget);
		System.out.println("IsActive: " + isActive);
	}
}