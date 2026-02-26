class Movie{

   static String movieName;
   static String heroName;
   static String heroineName;
   static String director;
   static double budget;
   static int duration;
   static String language;

   public static boolean createMovie(String mName,String hero,String heroine,
                                     String dir,double bud,int dur,String lang){

      boolean isMovieCreated=false;

      boolean isMname=false;
      boolean isHero=false;
      boolean isHeroine=false;
      boolean isDirector=false;
      boolean isBudget=false;
      boolean isDuration=false;
      boolean isLanguage=false;

      if(mName!=null && !mName.isEmpty()){
         movieName=mName;
         isMname=true;
      }else{
         System.out.println("movie name invalid");
      }

      if(hero!=null && !hero.isEmpty()){
         heroName=hero;
         isHero=true;
      }else{
         System.out.println("hero invalid");
      }

      if(heroine!=null && !heroine.isEmpty()){
         heroineName=heroine;
         isHeroine=true;
      }else{
         System.out.println("heroine invalid");
      }

      if(dir!=null && !dir.isEmpty()){
         director=dir;
         isDirector=true;
      }else{
         System.out.println("director invalid");
      }

      if(bud>=0 && bud<=1000){
         budget=bud;
         isBudget=true;
      }else{
         System.out.println("budget invalid");
      }

      if(dur>0 && dur<=300){
         duration=dur;
         isDuration=true;
      }else{
         System.out.println("duration invalid");
      }

      if(lang!=null && !lang.isEmpty()){
         language=lang;
         isLanguage=true;
      }else{
         System.out.println("language invalid");
      }

      if(isMname && isHero && isHeroine && isDirector &&
         isBudget && isDuration && isLanguage){
         isMovieCreated=true;
      }

      return isMovieCreated;
   }

   public static void getMovie(){

      System.out.println("Movie: "+movieName);
      System.out.println("Hero: "+heroName);
      System.out.println("Heroine: "+heroineName);
      System.out.println("Director: "+director);
      System.out.println("Budget: "+budget+" Cr");
      System.out.println("Duration: "+duration+" min");
      System.out.println("Language: "+language);
      System.out.println("---------------------");
   }
}