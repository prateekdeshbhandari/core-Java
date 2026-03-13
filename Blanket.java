class Blanket{

String brand;
String color;
String material;
int size;
double price;
boolean warm;

Blanket(String brand,String color,String material,int size,double price,boolean warm){

this.brand=brand;
this.color=color;
this.material=material;
this.size=size;
this.price=price;
this.warm=warm;

System.out.println("Blanket :"+brand+" "+color+" "+material+" "+size+" "+price+" "+warm);
}
}