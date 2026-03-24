class TelevisionExecutor {

    public static void main(String[] args) {

        Television tv = new Television();

        tv.getChannel("Star Plus");
        tv.getChannel("Zee TV");
        tv.getChannel("Colors");
        tv.getChannel("Sony TV");
        tv.getChannel("Sun TV");
        tv.getChannel("Star Vijay");
        tv.getChannel("ETV Telugu");
        tv.getChannel("Asianet");
        tv.getChannel("DD National");
        tv.getChannel("Discovery Channel");
        tv.getChannel("National Geographic");
        tv.getChannel("Animal Planet");
        tv.getChannel("Cartoon Network");
        tv.getChannel("Pogo");
        tv.getChannel("Nickelodeon");
        tv.getChannel("History TV18");
        tv.getChannel("CNN News");

        tv.printChannels();
    }
}