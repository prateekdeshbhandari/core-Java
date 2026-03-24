class Museum {

    String historicalMonuments[] = new String[16];
    int index;

    public boolean getMonument(String monument) {
        boolean isAdded = false;

        if (monument != null && !monument.isEmpty()) {
            historicalMonuments[index] = monument;
            index++;
            isAdded = true;
        } else {
            System.out.println(monument + " invalid");
        }

        return isAdded;
    }

    public void printMonuments() {
        for (String m : historicalMonuments) {
            System.out.println("Monument name is: " + m);
        }
    }
}

