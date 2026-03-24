class ElectricalShop {

    String appliances[] = new String[20];
    int index;

    public boolean getAppliance(String appliance) {
        boolean isAdded = false;

        if (appliance != null && !appliance.isEmpty()) {
            appliances[index] = appliance;
            index++;
            isAdded = true;
        } else {
            System.out.println(appliance + " invalid");
        }

        return isAdded;
    }

    public void printAppliances() {
        for (String a : appliances) {
            System.out.println("Appliance name is: " + a);
        }
    }
}

