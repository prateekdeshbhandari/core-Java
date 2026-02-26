class PharmaceuticalCompany{

   static String companyName;
   static String medicineName;
   static String type;
   static double price;
   static int quantity;
   static String expiryDate;
   static String manufacturer;
   static boolean isAvailable;
   static String country;

   public static boolean createMedicine(String comp,String med,String typ,double pric,int qty,String exp,String manu,boolean avail,String coun){

      boolean isMedicineCreated=false;

      boolean isCompany=false;
      boolean isMedicine=false;
      boolean isType=false;
      boolean isPrice=false;
      boolean isQuantity=false;
      boolean isExpiry=false;
      boolean isManufacturer=false;
      boolean isAvailableValid=false;
      boolean isCountry=false;

      if(comp!=null && !comp.isEmpty()){
         companyName=comp;
         isCompany=true;
      }else{
         System.out.println("company invalid");
      }

      if(med!=null && !med.isEmpty()){
         medicineName=med;
         isMedicine=true;
      }else{
         System.out.println("medicine invalid");
      }

      if(typ!=null && !typ.isEmpty()){
         type=typ;
         isType=true;
      }else{
         System.out.println("type invalid");
      }

      if(pric>=0 && pric<=5000){
         price=pric;
         isPrice=true;
      }else{
         System.out.println("price invalid");
      }

      if(qty>0 && qty<=1000){
         quantity=qty;
         isQuantity=true;
      }else{
         System.out.println("quantity invalid");
      }

      if(exp!=null && !exp.isEmpty()){
         expiryDate=exp;
         isExpiry=true;
      }else{
         System.out.println("expiry invalid");
      }

      if(manu!=null && !manu.isEmpty()){
         manufacturer=manu;
         isManufacturer=true;
      }else{
         System.out.println("manufacturer invalid");
      }

      if(avail){
         isAvailable=avail;
         isAvailableValid=true;
      }else{
         System.out.println("availability invalid");
      }

      if(coun!=null && !coun.isEmpty()){
         country=coun;
         isCountry=true;
      }else{
         System.out.println("country invalid");
      }

      if(isCompany && isMedicine && isType && isPrice &&
         isQuantity && isExpiry && isManufacturer &&
         isAvailableValid && isCountry){

         isMedicineCreated=true;
      }

      return isMedicineCreated;
   }

   public static void getMedicine(){

      System.out.println("Company: "+companyName);
      System.out.println("Medicine: "+medicineName);
      System.out.println("Type: "+type);
      System.out.println("Price: "+price);
      System.out.println("Quantity: "+quantity);
      System.out.println("Expiry: "+expiryDate);
      System.out.println("Manufacturer: "+manufacturer);
      System.out.println("Available: "+isAvailable);
      System.out.println("Country: "+country);
      System.out.println("------------------------");
   }
}