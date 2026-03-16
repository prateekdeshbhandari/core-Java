class Machine {
	int machineId;
	String machineName;
	String type;
	double powerConsumption;
	boolean isAutomated;
	public void getMachineDetails() {
		System.out.println("Machine Id: " + machineId);
		System.out.println("Machine Name: " + machineName);
		System.out.println("Type: " + type);
		System.out.println("Power Consumption: " + powerConsumption);
		System.out.println("Automated: " + isAutomated);
	}
}
 