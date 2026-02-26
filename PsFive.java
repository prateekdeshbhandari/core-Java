class PsFive {

   static String gameName;
   static String version;
   static double price;
   static int size;
   static String category;
   static boolean isOnline;
   static String developer;

   public static boolean createApp(String name,String ver,double pric,int siz,String cat,boolean online,String dev){

      boolean isAppCreated=false;
      boolean isGameName=false;
      boolean isVersion=false;
      boolean isPrice=false;
      boolean isSize=false;
      boolean isCategory=false;
      boolean isOnlineValid=false;
      boolean isDeveloper=false;

      if(name!=null && !name.isEmpty()){
         System.out.println("game name checking");
         gameName=name;
         isGameName=true;
         System.out.println("game name is valid");
      }else{
         System.out.println("game name is invalid");
      }

      if(ver!=null && !ver.isEmpty()){
         System.out.println("version checking");
         version=ver;
         isVersion=true;
         System.out.println("version is valid");
      }else{
         System.out.println("version is invalid");
      }

      if(pric>=0 && pric<=10000){
         System.out.println("price checking");
         price=pric;
         isPrice=true;
         System.out.println("price is valid");
      }else{
         System.out.println("price is invalid");
      }

      if(siz>=0 && siz<=500){
         System.out.println("size checking");
         size=siz;
         isSize=true;
         System.out.println("size is valid");
      }else{
         System.out.println("size is invalid");
      }

      if(cat!=null && !cat.isEmpty()){
         System.out.println("category checking");
         category=cat;
         isCategory=true;
         System.out.println("category is valid");
      }else{
         System.out.println("category is invalid");
      }

      if(online){
         System.out.println("online checking");
         isOnline=online;
         isOnlineValid=true;
         System.out.println("online is valid");
      }else{
         System.out.println("online is invalid");
      }

      if(dev!=null && !dev.isEmpty()){
         System.out.println("developer checking");
         developer=dev;
         isDeveloper=true;
         System.out.println("developer is valid");
      }else{
         System.out.println("developer is invalid");
      }

      if(isGameName==true && isVersion==true && isPrice==true && isSize==true &&
         isCategory==true && isOnlineValid==true && isDeveloper==true){
         isAppCreated=true;
      }

      return isAppCreated;
   }

   public static void getAppDetails(){
      System.out.println("game name is "+gameName);
      System.out.println("version is "+version);
      System.out.println("price is "+price);
      System.out.println("size is "+size+"GB");
      System.out.println("category is "+category);
      System.out.println("online is "+isOnline);
      System.out.println("developer is "+developer);
   }
}