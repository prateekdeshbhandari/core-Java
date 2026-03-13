class ShoeLace{

String brand;
String color;
String material;
double price;
int length;
boolean elastic;
String style;
String country;
String packaging;
int warranty;

ShoeLace(String brand,String color,String material,double price,int length,boolean elastic,String style,String country,String packaging,int warranty){

this.brand=brand;
this.color=color;
this.material=material;
this.price=price;
this.length=length;
this.elastic=elastic;
this.style=style;
this.country=country;
this.packaging=packaging;
this.warranty=warranty;
System.out.println("Brand : "+brand);
System.out.println("Color : "+color);
System.out.println("Material : "+material);
System.out.println("Price : "+price);
System.out.println("Length : "+length);
System.out.println("Elastic : "+elastic);
System.out.println("Style : "+style);
System.out.println("Country : "+country);
System.out.println("Packaging : "+packaging);
System.out.println("Warranty : "+warranty);
}

}