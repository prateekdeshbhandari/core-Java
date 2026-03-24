class Goa {

    String beachNames[] = new String[19];
    int index;

    public boolean getBeach(String beach) {
        boolean isAdded = false;

        if (beach != null && !beach.isEmpty()) {
            beachNames[index] = beach;
            index++;
            isAdded = true;
        } else {
            System.out.println(beach + " invalid");
        }

        return isAdded;
    }

    public void printBeaches() {
        for (String b : beachNames) {
            System.out.println("Beach name is: " + b);
        }
    }
}

