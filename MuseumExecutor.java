class MuseumExecutor {

    public static void main(String[] args) {

        Museum museum = new Museum();

        museum.getMonument("Taj Mahal");
        museum.getMonument("Qutub Minar");
        museum.getMonument("Red Fort");
        museum.getMonument("India Gate");
        museum.getMonument("Hampi");
        museum.getMonument("Charminar");
        museum.getMonument("Gateway of India");
        museum.getMonument("Mysore Palace");
        museum.getMonument("Konark Sun Temple");
        museum.getMonument("Ajanta Caves");
        museum.getMonument("Ellora Caves");
        museum.getMonument("Gol Gumbaz");
        museum.getMonument("Sanchi Stupa");
        museum.getMonument("Jaisalmer Fort");
        museum.getMonument("Meenakshi Temple");
        museum.getMonument("Brihadeeswara Temple");

        museum.printMonuments();
    }
}