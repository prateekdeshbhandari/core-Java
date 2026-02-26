class Lg{

   static String brandName;
   static String modelName;
   static double price;
   static int capacity;
   static String color;
   static boolean isDoubleDoor;
   static boolean hasFreezer;
   static int warranty;
   static String energyRating;
   static String country;

   public static boolean createRefrigerator(String brand,String model,double pric,int cap,String col,boolean doubleDoor,boolean freezer,
int warr,String rating,String coun){

      boolean isFridgeCreated=false;

      boolean isBrand=false;
      boolean isModel=false;
      boolean isPrice=false;
      boolean isCapacity=false;
      boolean isColor=false;
      boolean isDouble=false;
      boolean isFreezer=false;
      boolean isWarranty=false;
      boolean isRating=false;
      boolean isCountry=false;

      if(brand!=null && !brand.isEmpty()){
         brandName=brand;
         isBrand=true;
      }else{
         System.out.println("brand invalid");
      }

      if(model!=null && !model.isEmpty()){
         modelName=model;
         isModel=true;
      }else{
         System.out.println("model invalid");
      }

      if(pric>=0 && pric<=200000){
         price=pric;
         isPrice=true;
      }else{
         System.out.println("price invalid");
      }

      if(cap>=50 && cap<=1000){
         capacity=cap;
         isCapacity=true;
      }else{
         System.out.println("capacity invalid");
      }

      if(col!=null && !col.isEmpty()){
         color=col;
         isColor=true;
      }else{
         System.out.println("color invalid");
      }

      if(doubleDoor){
         isDoubleDoor=doubleDoor;
         isDouble=true;
      }else{
         System.out.println("double door invalid");
      }

      if(freezer){
         hasFreezer=freezer;
         isFreezer=true;
      }else{
         System.out.println("freezer invalid");
      }

      if(warr>=0 && warr<=20){
         warranty=warr;
         isWarranty=true;
      }else{
         System.out.println("warranty invalid");
      }

      if(rating!=null && !rating.isEmpty()){
         energyRating=rating;
         isRating=true;
      }else{
         System.out.println("rating invalid");
      }

      if(coun!=null && !coun.isEmpty()){
         country=coun;
         isCountry=true;
      }else{
         System.out.println("country invalid");
      }

      if(isBrand && isModel && isPrice && isCapacity && isColor &&
         isDouble && isFreezer && isWarranty && isRating && isCountry){

         isFridgeCreated=true;
      }

      return isFridgeCreated;
   }

   public static void getRefrigeratorDetails(){

      System.out.println("Brand: "+brandName);
      System.out.println("Model: "+modelName);
      System.out.println("Price: "+price);
      System.out.println("Capacity: "+capacity+"L");
      System.out.println("Color: "+color);
      System.out.println("DoubleDoor: "+isDoubleDoor);
      System.out.println("Freezer: "+hasFreezer);
      System.out.println("Warranty: "+warranty+" years");
      System.out.println("EnergyRating: "+energyRating);
      System.out.println("Country: "+country);
      System.out.println("----------------------");
   }
}