class WashingMachine{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the WashingMachine on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the WashingMachine off");
}
return isConected;
}
}
