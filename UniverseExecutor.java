class UniverseExecutor {

    public static void main(String[] args) {

        Universe universe = new Universe();

        universe.getGalaxy("Milky Way");
        universe.getGalaxy("Andromeda");
        universe.getGalaxy("Triangulum");
        universe.getGalaxy("Whirlpool");
        universe.getGalaxy("Sombrero");
        universe.getGalaxy("Pinwheel");
        universe.getGalaxy("Cartwheel");
        universe.getGalaxy("Black Eye Galaxy");
        universe.getGalaxy("Cigar Galaxy");
        universe.getGalaxy("Sunflower Galaxy");
        universe.getGalaxy("Messier 87");
        universe.getGalaxy("Centaurus A");
        universe.getGalaxy("NGC 1300");
        universe.getGalaxy("NGC 6744");
        universe.getGalaxy("IC 1101");
        universe.getGalaxy("Hoag's Object");
        universe.getGalaxy("Large Magellanic Cloud");

        universe.printGalaxies();
    }
}