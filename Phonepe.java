class Phonepe {

    String insuranceNames[] = new String[27];
    int index;

    public boolean getInsurance(String insurance) {
        boolean isAdded = false;

        if (insurance != null && !insurance.isEmpty()) {
            insuranceNames[index] = insurance;
            index++;
            isAdded = true;
        } else {
            System.out.println(insurance + " invalid");
        }

        return isAdded;
    }

    public void printInsurance() {
        for (String name : insuranceNames) {
            System.out.println("Insurance name is: " + name);
        }
    }
}