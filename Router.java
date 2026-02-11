class Router{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the Router on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the Router off");
}
return isConected;
}
}

