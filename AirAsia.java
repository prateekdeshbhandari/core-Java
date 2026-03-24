class AirAsia {

    String passengers[] = new String[30];
    int index;

    public boolean getPassenger(String passenger) {
        boolean isAdded = false;

        if (passenger != null && !passenger.isEmpty()) {
            passengers[index] = passenger;
            index++;
            isAdded = true;
        } else {
            System.out.println(passenger + " invalid");
        }

        return isAdded;
    }

    public void printPassengers() {
        for (String p : passengers) {
            System.out.println("Passenger name is: " + p);
        }
    }
}

