class Generator{

static boolean isConected;

static boolean onoroff(){
if(isConected==false){
isConected=true;
System.out.println("the Generator on ");
}
else if(isConected==true){
isConected=false;
System.out.println("the Generator off");
}
return isConected;
}
}
