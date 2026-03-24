class CricBuzExecutor {

    public static void main(String[] args) {

        CricBuz cric = new CricBuz();

        cric.getTeam("India");
        cric.getTeam("Australia");
        cric.getTeam("England");
        cric.getTeam("Pakistan");
        cric.getTeam("South Africa");
        cric.getTeam("New Zealand");
        cric.getTeam("Sri Lanka");
        cric.getTeam("West Indies");

        cric.printTeams();
    }
}