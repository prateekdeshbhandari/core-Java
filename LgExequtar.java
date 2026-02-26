class LgExequtar{

   public static void main(String[] args){

      boolean fridge=Lg.createRefrigerator("LG","GL-I292RPZL",32000,260,
                     "Silver",true,true,10,"5Star","India");
      if(fridge){
         Lg.getRefrigeratorDetails();
      }

      fridge=Lg.createRefrigerator("LG","GL-T402JDSY",45000,360,
                     "Gray",true,true,10,"4Star","India");
      if(fridge){
         Lg.getRefrigeratorDetails();
      }

      fridge=Lg.createRefrigerator("LG","GL-B257HDSY",75000,650,
                     "Black",true,true,12,"5Star","Korea");
      if(fridge){
         Lg.getRefrigeratorDetails();
      }

      fridge=Lg.createRefrigerator("LG","GL-D201ABPY",18000,190,
                     "Blue",false,true,8,"3Star","India");
      if(fridge){
         Lg.getRefrigeratorDetails();
      }

      fridge=Lg.createRefrigerator("LG","GL-S292RDSX",29000,270,
                     "Red",true,true,10,"4Star","India");
      if(fridge){
         Lg.getRefrigeratorDetails();
      }
   }
}