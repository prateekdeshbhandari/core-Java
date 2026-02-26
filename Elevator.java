class Elevator{

   static String brandName;
   static String type;
   static int capacity;
   static int floors;
   static boolean isAutomatic;
   static double speed;
   static String location;

   public static boolean createElevator(String brand,String typ,int cap,int floor,boolean auto,double spd,String loc){

      boolean isCreated=false;

      boolean isBrand=false;
      boolean isType=false;
      boolean isCapacity=false;
      boolean isFloors=false;
      boolean isAuto=false;
      boolean isSpeed=false;
      boolean isLocation=false;

      if(brand!=null && !brand.isEmpty()){
         brandName=brand;
         isBrand=true;
      }else{
         System.out.println("brand invalid");
      }

      if(typ!=null && !typ.isEmpty()){
         type=typ;
         isType=true;
      }else{
         System.out.println("type invalid");
      }

      if(cap>0 && cap<=2000){
         capacity=cap;
         isCapacity=true;
      }else{
         System.out.println("capacity invalid");
      }

      if(floor>0 && floor<=100){
         floors=floor;
         isFloors=true;
      }else{
         System.out.println("floors invalid");
      }

      if(auto){
         isAutomatic=auto;
         isAuto=true;
      }else{
         System.out.println("automatic invalid");
      }

      if(spd>0 && spd<=20){
         speed=spd;
         isSpeed=true;
      }else{
         System.out.println("speed invalid");
      }

      if(loc!=null && !loc.isEmpty()){
         location=loc;
         isLocation=true;
      }else{
         System.out.println("location invalid");
      }

      if(isBrand && isType && isCapacity && isFloors &&
         isAuto && isSpeed && isLocation){
         isCreated=true;
      }

      return isCreated;
   }

   public static void getElevator(){

      System.out.println("Brand: "+brandName);
      System.out.println("Type: "+type);
      System.out.println("Capacity: "+capacity+" kg");
      System.out.println("Floors: "+floors);
      System.out.println("Automatic: "+isAutomatic);
      System.out.println("Speed: "+speed+" m/s");
      System.out.println("Location: "+location);
      System.out.println("---------------------");
   }
}