class Camera {

   static String brandName;
   static String modelName;
   static double price;
  static  int megapixel;
   static String lensType;
  static  boolean isWifi;
   static boolean is4K;
   static String cameraColor;
   static int batteryLife;
   static String storageType;
   
	public static boolean cameraDetils(String brand,String model,double pric,int magapix,String lensTyp,boolean wifi,boolean i4k,String color,int batterLifes,String storage){
	boolean isCameraDetils=false;
	boolean isBrandName=false;
	boolean isModelName=false;
	boolean isprice=false;
	boolean ismagapexil=false;
	boolean islenstype=false;
	boolean iswifii=false;
	boolean ise4k=false;
	boolean isCameraColor=false;
	boolean isBatterLife=false	;
	boolean isStorage=false;
	
	if(brand!=null&&!brand.isEmpty()){
		System.out.println("brand name chaking");
		brandName=brand;
		isBrandName=true;
		System.out.println("brand name is valid");
	}
	else{
			System.out.println("brand name is invalid");
	}
	if(model!=null&&!model.isEmpty()){
		System.out.println("mode name chaking");
		modelName=model;
		isModelName=true;
		System.out.println("model name is valid");
	}
	else{
			System.out.println("model name is invalid");
	}
if(pric>=0&&pric<=1000000){
		System.out.println("price chaking");
		price=pric;
		isprice=true;
		System.out.println("price is valid");
	}
	else{
			System.out.println("price is invalid");
	}
if(magapix>=0&&magapix<=100){
		System.out.println("magapix chaking");
		megapixel=magapix;
		ismagapexil=true;
		System.out.println("magapix is valid");
	}
	else{
			System.out.println("megapixel is invalid");
	}
if(lensTyp!=null&&!lensTyp.isEmpty()){
		System.out.println("lensType chaking");
		lensType=lensTyp;
		islenstype=true;
		System.out.println("lensType is valid");
	}
	else{
			System.out.println("lensType is invalid");
	}
if(wifi){
		System.out.println("isWifi chaking");
		isWifi=wifi;
		iswifii=true;
		System.out.println("isWifi is valid");
	}
	else{
			System.out.println("isWifi is invalid");
	}
if(i4k){
		System.out.println("is4K chaking");
		is4K=i4k;
		ise4k=true;
		System.out.println("is4K is valid");
	}
	else{
			System.out.println("is4K is invalid");
	}
if(color!=null&&!color.isEmpty()){
		System.out.println("CameraColor chaking");
		cameraColor=color;
		isCameraColor=true;
		System.out.println("CameraColor is valid");
	}
	else{
			System.out.println("CameraColor is invalid");
	}
if(batterLifes>=0&&batterLifes<=10){
		System.out.println("BatterLife chaking");
		batteryLife=batterLifes;
		isBatterLife=true;
		System.out.println("BatterLife is valid");
	}
	else{
			System.out.println("BatterLife is invalid");
	}
if(storage!=null&&!storage.isEmpty()){
		System.out.println("Storage chaking");
		storageType=storage;
		isStorage=true;
		System.out.println("Storage is valid");
	}
	else{
			System.out.println("Storage is invalid");
	}	
	if(isBrandName==true&&isModelName==true&&isprice==true&&ismagapexil==true&&islenstype==true&&isWifi==true&&ise4k==true&&isCameraColor==true&&isBatterLife==true&&isStorage==true){
	isCameraDetils=true;
	}
	return isCameraDetils;
	}
	public static void getBranddetils(){
		System.out.println("the brand name is"+brandName);
		System.out.println("the model name is"+modelName);
		System.out.println("the price  is"+price);
		System.out.println("the megapixel  is"+megapixel);
		System.out.println("the lensType  is"+lensType);
		System.out.println("the isWifi is"+isWifi);
		System.out.println("the is4K is"+is4K);
		System.out.println("the cameraColor is"+cameraColor);
		System.out.println("the batteryLife is"+batteryLife);
		System.out.println("the storageType is"+storageType);
		
	}
}