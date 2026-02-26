class Forever24Exequtar{

   public static void main(String[] args){

      boolean cloth=Forever24.createCloth("Forever24","T-Shirt","M","Black", 999,"Cotton","Men",true,50,"Regular","Plain","India");
      if(cloth){
         Forever24.getCloth();
      }

      cloth=Forever24.createCloth("Forever24","Jeans","L","Blue", 1999,"Denim","Men",true,30,"Slim", "Solid","USA");
      if(cloth){
         Forever24.getCloth();
      }

      cloth=Forever24.createCloth("Forever24","Dress","S","Red",2499,"Silk","Women",true,20,"Regular","Floral","France");
      if(cloth){
         Forever24.getCloth();
      }

      cloth=Forever24.createCloth("Forever24","Jacket","XL","Brown",3499,"Leather","Men",true,15,"Regular","Plain","Germany");
      if(cloth){
         Forever24.getCloth();
      }

      cloth=Forever24.createCloth("Forever24","Kurti","M","Green", 1299,"Cotton","Women",true,40,"Regular","Printed","India");
      if(cloth){
         Forever24.getCloth();
      }
	  
   }
}