class WaterPump{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the WaterPump on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the WaterPump off");
}
return isConected;
}
}


