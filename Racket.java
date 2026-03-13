class Racket{

String brand;
String type;
double weight;
String color;
int length;
int gripSize;
double price;
String material;
boolean cover;
int tension;

Racket(String brand,String type,double weight,String color,int length,int gripSize,double price,String material,boolean cover,int tension){

this.brand=brand;
this.type=type;
this.weight=weight;
this.color=color;
this.length=length;
this.gripSize=gripSize;
this.price=price;
this.material=material;
this.cover=cover;
this.tension=tension;

System.out.println("Racket :"+brand+" "+type+" "+weight+" "+color+" "+length+" "+gripSize+" "+price+" "+material+" "+cover+" "+tension);

}
}