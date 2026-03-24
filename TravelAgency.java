class TravelAgency {

    String places[] = new String[17];
    int index;

    public boolean getPlace(String place) {
        boolean isAdded = false;

        if (place != null && !place.isEmpty()) {
            places[index] = place;
            index++;
            isAdded = true;
        } else {
            System.out.println(place + " invalid");
        }

        return isAdded;
    }

    public void printPlaces() {
        for (String p : places) {
            System.out.println("Place name is: " + p);
        }
    }
}

