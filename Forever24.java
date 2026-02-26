class Forever24{

   static String brandName;
   static String clothType;
   static String size;
   static String color;
   static double price;
   static String material;
   static String gender;
   static boolean isAvailable;
   static int stock;
   static String fitType;
   static String pattern;
   static String country;

   public static boolean createCloth(String brand,String type,String siz,String col, double pric,String mat,String gen, boolean available,int stk,String fit, String pat,String coun){

      boolean isClothCreated=false;

      boolean isBrand=false;
      boolean isType=false;
      boolean isSize=false;
      boolean isColor=false;
      boolean isPrice=false;
      boolean isMaterial=false;
      boolean isGender=false;
      boolean isAvailableValid=false;
      boolean isStock=false;
      boolean isFit=false;
      boolean isPattern=false;
      boolean isCountry=false;

      if(brand!=null && !brand.isEmpty()){
         brandName=brand;
         isBrand=true;
      }

      if(type!=null && !type.isEmpty()){
         clothType=type;
         isType=true;
      }

      if(siz!=null && !siz.isEmpty()){
         size=siz;
         isSize=true;
      }

      if(col!=null && !col.isEmpty()){
         color=col;
         isColor=true;
      }

      if(pric>=0 && pric<=50000){
         price=pric;
         isPrice=true;
      }

      if(mat!=null && !mat.isEmpty()){
         material=mat;
         isMaterial=true;
      }

      if(gen!=null && !gen.isEmpty()){
         gender=gen;
         isGender=true;
      }

      if(available){
         isAvailable=available;
         isAvailableValid=true;
      }

      if(stk>=0 && stk<=1000){
         stock=stk;
         isStock=true;
      }

      if(fit!=null && !fit.isEmpty()){
         fitType=fit;
         isFit=true;
      }

      if(pat!=null && !pat.isEmpty()){
         pattern=pat;
         isPattern=true;
      }

      if(coun!=null && !coun.isEmpty()){
         country=coun;
         isCountry=true;
      }

      if(isBrand && isType && isSize && isColor && isPrice &&
         isMaterial && isGender && isAvailableValid &&
         isStock && isFit && isPattern && isCountry){

         isClothCreated=true;
      }

      return isClothCreated;
   }

   public static void getCloth(){

      System.out.println("Brand: "+brandName);
      System.out.println("Type: "+clothType);
      System.out.println("Size: "+size);
      System.out.println("Color: "+color);
      System.out.println("Price: "+price);
      System.out.println("Material: "+material);
      System.out.println("Gender: "+gender);
      System.out.println("Available: "+isAvailable);
      System.out.println("Stock: "+stock);
      System.out.println("Fit: "+fitType);
      System.out.println("Pattern: "+pattern);
      System.out.println("Country: "+country);
      System.out.println("------------------------");
   }
}