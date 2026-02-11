class Heater{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the Heater on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the Heater off");
}
return isConected;
}
}


