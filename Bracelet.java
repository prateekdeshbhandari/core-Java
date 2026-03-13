class Bracelet{

String brand;
String color;
String material;
double price;
double weight;
int size;
boolean adjustable;
String type;
String gender;
String country;
String design;
String pattern;
String finish;
String gemstone;
String closure;
int warranty;
boolean waterproof;
String style;
String occasion;
String packaging;

Bracelet(String brand,String color,String material,double price,double weight,int size,boolean adjustable,String type,String gender,String country,String design,String pattern,String finish,String gemstone,String closure,int warranty,boolean waterproof,String style,String occasion,String packaging){

this.brand=brand;
this.color=color;
this.material=material;
this.price=price;
this.weight=weight;
this.size=size;
this.adjustable=adjustable;
this.type=type;
this.gender=gender;
this.country=country;
this.design=design;
this.pattern=pattern;
this.finish=finish;
this.gemstone=gemstone;
this.closure=closure;
this.warranty=warranty;
this.waterproof=waterproof;
this.style=style;
this.occasion=occasion;
this.packaging=packaging;
System.out.println("Bracelet : " + brand+" "+color+" "+material+" "+price+" "+weight+" "+size+" "+adjustable+" "+type+" "+gender+" "+country+" "+design+" "+pattern+" "+finish+" "+gemstone+" "+closure+" "+warranty+" "+waterproof+" "+style+" "+occasion+" "+packaging);
}

}