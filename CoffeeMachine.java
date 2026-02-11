class CoffeeMachine{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the CoffeeMachine on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the CoffeeMachine off");
}
return isConected;
}
}
