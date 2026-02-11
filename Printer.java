class Printer{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the Printer on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the Printer off");
}
return isConected;
}
}


