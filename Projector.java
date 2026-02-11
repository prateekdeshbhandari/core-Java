class Projector{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the Projector on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the Projector off");
}
return isConected;
}
}

