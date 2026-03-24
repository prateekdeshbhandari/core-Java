class StateExecutor {

    public static void main(String[] args) {

        State state = new State();

        state.getHighway("NH 44");
        state.getHighway("NH 48");
        state.getHighway("NH 16");
        state.getHighway("NH 66");
        state.getHighway("NH 19");
        state.getHighway("NH 27");
        state.getHighway("NH 52");
        state.getHighway("NH 30");
        state.getHighway("NH 75");

        state.printHighways();
    }
}