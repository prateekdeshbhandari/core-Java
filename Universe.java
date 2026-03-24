class Universe {

    String galaxies[] = new String[17];
    int index;

    public boolean getGalaxy(String galaxy) {
        boolean isAdded = false;

        if (galaxy != null && !galaxy.isEmpty()) {
            galaxies[index] = galaxy;
            index++;
            isAdded = true;
        } else {
            System.out.println(galaxy + " invalid");
        }

        return isAdded;
    }

    public void printGalaxies() {
        for (String g : galaxies) {
            System.out.println("Galaxy name is: " + g);
        }
    }
}

