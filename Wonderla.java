class Wonderla {

    String waterGames[] = new String[20];
    int index;

    public boolean getWaterGame(String game) {
        boolean isAdded = false;

        if (game != null && !game.isEmpty()) {
            waterGames[index] = game;
            index++;
            isAdded = true;
        } else {
            System.out.println(game + " invalid");
        }

        return isAdded;
    }

    public void printWaterGames() {
        for (String g : waterGames) {
            System.out.println("Water game is: " + g);
        }
    }
}

