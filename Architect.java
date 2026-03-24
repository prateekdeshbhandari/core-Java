class Architect {

    String interiorDesignNames[] = new String[11];
    int index;

    public boolean getDesign(String design) {
        boolean isAdded = false;

        if (design != null && !design.isEmpty()) {
            interiorDesignNames[index] = design;
            index++;
            isAdded = true;
        } else {
            System.out.println(design + " invalid");
        }

        return isAdded;
    }

    public void printDesigns() {
        for (String d : interiorDesignNames) {
            System.out.println("Interior design is: " + d);
        }
    }
}

