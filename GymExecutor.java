class GymExecutor {

    public static void main(String[] args) {

        Gym gym = new Gym();

        gym.getEquipment("Treadmill");
        gym.getEquipment("Dumbbells");
        gym.getEquipment("Barbell");
        gym.getEquipment("Bench Press");
        gym.getEquipment("Leg Press");
        gym.getEquipment("Pull Up Bar");
        gym.getEquipment("Elliptical");
        gym.getEquipment("Stationary Bike");
        gym.getEquipment("Cable Machine");
        gym.getEquipment("Smith Machine");
        gym.getEquipment("Kettlebell");
        gym.getEquipment("Resistance Bands");
        gym.getEquipment("Rowing Machine");
        gym.getEquipment("Stepper");
        gym.getEquipment("Ab Roller");
        gym.getEquipment("Medicine Ball");

        gym.printEquipments();
    }
}