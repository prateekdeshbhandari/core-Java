class Gym {

    String equipments[] = new String[16];
    int index;

    public boolean getEquipment(String equipment) {
        boolean isAdded = false;

        if (equipment != null && !equipment.isEmpty()) {
            equipments[index] = equipment;
            index++;
            isAdded = true;
        } else {
            System.out.println(equipment + " invalid");
        }

        return isAdded;
    }

    public void printEquipments() {
        for (String eq : equipments) {
            System.out.println("Equipment name is: " + eq);
        }
    }

}