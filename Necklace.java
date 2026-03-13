class Necklace{

String brand;
String color;
String material;
double price;
double weight;
int length;
boolean adjustable;
String type;
String gender;
String country;
String design;
String pattern;
String finish;
String gemstone;
String clasp;
int warranty;
boolean waterproof;
String style;
String occasion;
String packaging;

Necklace(String brand,String color,String material,double price,double weight,int length,boolean adjustable,String type,String gender,String country,String design,String pattern,String finish,String gemstone,String clasp,int warranty,boolean waterproof,String style,String occasion,String packaging){

this.brand=brand;
this.color=color;
this.material=material;
this.price=price;
this.weight=weight;
this.length=length;
this.adjustable=adjustable;
this.type=type;
this.gender=gender;
this.country=country;
this.design=design;
this.pattern=pattern;
this.finish=finish;
this.gemstone=gemstone;
this.clasp=clasp;
this.warranty=warranty;
this.waterproof=waterproof;
this.style=style;
this.occasion=occasion;
this.packaging=packaging;
System.out.println("Necklace : "+brand+" "+color+" "+material+" "+price+" "+weight+" "+length+" "+adjustable+" "+type+" "+gender+" "+country+" "+design+" "+pattern+" "+finish+" "+gemstone+" "+clasp+" "+warranty+" "+waterproof+" "+style+" "+occasion+" "+packaging);
}

}