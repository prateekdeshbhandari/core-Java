class TravelAgencyExecutor {

    public static void main(String[] args) {

        TravelAgency travel = new TravelAgency();

        travel.getPlace("Goa");
        travel.getPlace("Manali");
        travel.getPlace("Shimla");
        travel.getPlace("Ooty");
        travel.getPlace("Munnar");
        travel.getPlace("Kerala");
        travel.getPlace("Jaipur");
        travel.getPlace("Udaipur");
        travel.getPlace("Agra");
        travel.getPlace("Delhi");
        travel.getPlace("Mumbai");
        travel.getPlace("Bangalore");
        travel.getPlace("Hyderabad");
        travel.getPlace("Kashmir");
        travel.getPlace("Darjeeling");
        travel.getPlace("Leh Ladakh");
        travel.getPlace("Andaman");

        travel.printPlaces();
    }
}