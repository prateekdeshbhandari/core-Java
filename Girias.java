class Girias{

   static String brandName;
   static String modelName;
   static double price;
   static int capacity;
   static String type;
   static boolean isFrontLoad;
   static boolean isSmart;
   static int warranty;
   static String color;
   static String country;

   public static boolean createWashingMachine(String brand,String model,double pric,int cap,String typ,boolean front,boolean smart,int warr,String col,String coun){

      boolean isCreated=false;

      boolean isBrand=false;
      boolean isModel=false;
      boolean isPrice=false;
      boolean isCapacity=false;
      boolean isType=false;
      boolean isFront=false;
      boolean isSmartValid=false;
      boolean isWarranty=false;
      boolean isColor=false;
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

      if(cap>=5 && cap<=20){
         capacity=cap;
         isCapacity=true;
      }else{
         System.out.println("capacity invalid");
      }

      if(typ!=null && !typ.isEmpty()){
         type=typ;
         isType=true;
      }else{
         System.out.println("type invalid");
      }

      if(front){
         isFrontLoad=front;
         isFront=true;
      }else{
         System.out.println("frontload invalid");
      }

      if(smart){
         isSmart=smart;
         isSmartValid=true;
      }else{
         System.out.println("smart invalid");
      }

      if(warr>=0 && warr<=15){
         warranty=warr;
         isWarranty=true;
      }else{
         System.out.println("warranty invalid");
      }

      if(col!=null && !col.isEmpty()){
         color=col;
         isColor=true;
      }else{
         System.out.println("color invalid");
      }

      if(coun!=null && !coun.isEmpty()){
         country=coun;
         isCountry=true;
      }else{
         System.out.println("country invalid");
      }

      if(isBrand && isModel && isPrice && isCapacity && isType &&
         isFront && isSmartValid && isWarranty && isColor && isCountry){

         isCreated=true;
      }

      return isCreated;
   }

   public static void getWashingMachine(){

      System.out.println("Brand: "+brandName);
      System.out.println("Model: "+modelName);
      System.out.println("Price: "+price);
      System.out.println("Capacity: "+capacity+"kg");
      System.out.println("Type: "+type);
      System.out.println("FrontLoad: "+isFrontLoad);
      System.out.println("Smart: "+isSmart);
      System.out.println("Warranty: "+warranty+" years");
      System.out.println("Color: "+color);
      System.out.println("Country: "+country);
      System.out.println("----------------------");
   }
}