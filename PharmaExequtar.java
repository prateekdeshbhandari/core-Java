class PharmaExequtar{

   public static void main(String[] args){

      boolean med=PharmaceuticalCompany.createMedicine("HealthCare Pharma","Paracetamol","Tablet", 50,100,"12-2027","HealthCare Ltd",true,"India");
      if(med){
         PharmaceuticalCompany.getMedicine();
      }

      med=PharmaceuticalCompany.createMedicine( "MediPlus","Amoxicillin","Capsule",120,50,"10-2026","MediPlus Ltd",true,"India");
      if(med){
         PharmaceuticalCompany.getMedicine();
      }

      med=PharmaceuticalCompany.createMedicine(
         "LifeCare","Cough Syrup","Syrup",
         90,40,"08-2026","LifeCare Pvt",true,"India");
      if(med){
         PharmaceuticalCompany.getMedicine();
      }

      med=PharmaceuticalCompany.createMedicine(
         "BioMed","Vitamin D","Tablet",
         200,60,"05-2027","BioMed Corp",true,"USA");
      if(med){
         PharmaceuticalCompany.getMedicine();
      }

      med=PharmaceuticalCompany.createMedicine(
         "Apollo Pharma","Insulin","Injection",
         450,20,"03-2026","Apollo Ltd",true,"India");
      if(med){
         PharmaceuticalCompany.getMedicine();
      }
   }
}