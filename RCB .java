class RCB {

    String playerNames[] = new String[15];
    int index;

    public boolean getPlayer(String player) {
        boolean isAdded = false;

        if (player != null && !player.isEmpty()) {
            playerNames[index] = player;
            index++;
            isAdded = true;
        } else {
            System.out.println(player + " invalid");
        }

        return isAdded;
    }

    public void printPlayers() {
        for (String p : playerNames) {
            System.out.println("Player name is: " + p);
        }
    }
}

