class CricBuz {

    String teamNames[] = new String[8];
    int index;

    public boolean getTeam(String team) {
        boolean isAdded = false;

        if (team != null && !team.isEmpty()) {
            teamNames[index] = team;
            index++;
            isAdded = true;
        } else {
            System.out.println(team + " invalid");
        }

        return isAdded;
    }

    public void printTeams() {
        for (String t : teamNames) {
            System.out.println("Team name is: " + t);
        }
    }
}

