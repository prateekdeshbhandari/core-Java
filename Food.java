class Food{

   static String foodName;
   static double price;
   static String type;
   static int quantity;
   static boolean isAvailable;

   public static boolean createFood(String name,double pric,String typ,int qty,boolean avail){

      boolean isFoodCreated=false;

      boolean isName=false;
      boolean isPrice=false;
      boolean isType=false;
      boolean isQty=false;
      boolean isAvail=false;

      if(name!=null && !name.isEmpty()){
         foodName=name;
         isName=true;
      }else{
         System.out.println("food name invalid");
      }

      if(pric>=0 && pric<=5000){
         price=pric;
         isPrice=true;
      }else{
         System.out.println("price invalid");
      }

      if(typ!=null && !typ.isEmpty()){
         type=typ;
         isType=true;
      }else{
         System.out.println("type invalid");
      }

      if(qty>0 && qty<=100){
         quantity=qty;
         isQty=true;
      }else{
         System.out.println("quantity invalid");
      }

      if(avail){
         isAvailable=avail;
         isAvail=true;
      }else{
         System.out.println("availability invalid");
      }

      if(isName && isPrice && isType && isQty && isAvail){
         isFoodCreated=true;
      }

      return isFoodCreated;
   }

   public static void getFood(){

      System.out.println("Food Name: "+foodName);
      System.out.println("Price: "+price);
      System.out.println("Type: "+type);
      System.out.println("Quantity: "+quantity);
      System.out.println("Available: "+isAvailable);
      System.out.println("-------------------");
   }
}