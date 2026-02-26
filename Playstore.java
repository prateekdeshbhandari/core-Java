class Playstore{

   static String appName;
   static String category;
   static double rating;
   static int downloads;
   static double size;
   static boolean isFree;
   static String developer;
   static String version;
   static String country;

   public static boolean createApp(String name,String cat,double rat,int down,double siz,boolean free,String dev,String ver,String coun){

      boolean isAppCreated=false;

      boolean isName=false;
      boolean isCategory=false;
      boolean isRating=false;
      boolean isDownloads=false;
      boolean isSize=false;
      boolean isFreeValid=false;
      boolean isDeveloper=false;
      boolean isVersion=false;
      boolean isCountry=false;

      if(name!=null && !name.isEmpty()){
         appName=name;
         isName=true;
      }else{
         System.out.println("app name invalid");
      }

      if(cat!=null && !cat.isEmpty()){
         category=cat;
         isCategory=true;
      }else{
         System.out.println("category invalid");
      }

      if(rat>=0 && rat<=5){
         rating=rat;
         isRating=true;
      }else{
         System.out.println("rating invalid");
      }

      if(down>=0 && down<=1000000000){
         downloads=down;
         isDownloads=true;
      }else{
         System.out.println("downloads invalid");
      }

      if(siz>=0 && siz<=5000){
         size=siz;
         isSize=true;
      }else{
         System.out.println("size invalid");
      }

      if(free){
         isFree=free;
         isFreeValid=true;
      }else{
         System.out.println("free app invalid");
      }

      if(dev!=null && !dev.isEmpty()){
         developer=dev;
         isDeveloper=true;
      }else{
         System.out.println("developer invalid");
      }

      if(ver!=null && !ver.isEmpty()){
         version=ver;
         isVersion=true;
      }else{
         System.out.println("version invalid");
      }

      if(coun!=null && !coun.isEmpty()){
         country=coun;
         isCountry=true;
      }else{
         System.out.println("country invalid");
      }

      if(isName && isCategory && isRating && isDownloads &&
         isSize && isFreeValid && isDeveloper && isVersion && isCountry){

         isAppCreated=true;
      }

      return isAppCreated;
   }

   public static void getAppDetails(){

      System.out.println("App Name: "+appName);
      System.out.println("Category: "+category);
      System.out.println("Rating: "+rating);
      System.out.println("Downloads: "+downloads);
      System.out.println("Size: "+size+"MB");
      System.out.println("Free: "+isFree);
      System.out.println("Developer: "+developer);
      System.out.println("Version: "+version);
      System.out.println("Country: "+country);
      System.out.println("----------------------");
   }
}