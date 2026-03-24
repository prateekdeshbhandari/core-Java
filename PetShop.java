class PetShop {

    String petAccessories[] = new String[20];
    int index;

    public boolean getAccessory(String accessory) {
        boolean isAdded = false;

        if (accessory != null && !accessory.isEmpty()) {
            petAccessories[index] = accessory;
            index++;
            isAdded = true;
        } else {
            System.out.println(accessory + " invalid");
        }

        return isAdded;
    }

    public void printAccessories() {
        for (String a : petAccessories) {
            System.out.println("Pet accessory is: " + a);
        }
    }
}

