class State {

    String highwayNames[] = new String[9];
    int index;

    public boolean getHighway(String highway) {
        boolean isAdded = false;

        if (highway != null && !highway.isEmpty()) {
            highwayNames[index] = highway;
            index++;
            isAdded = true;
        } else {
            System.out.println(highway + " invalid");
        }

        return isAdded;
    }

    public void printHighways() {
        for (String h : highwayNames) {
            System.out.println("Highway name is: " + h);
        }
    }
}

