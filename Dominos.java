class Dominos {

public static double getprice(String foodName) {
double price = 0.0;

if(foodName=="cheesepizza") {
price = 250;

}
else if(foodName=="margheritapizza") {
price = 220;

}
else if(foodName=="farmhousepizza") {
price = 280;

}
else if(foodName=="vegpizza") {
price = 240;

}
else if(foodName=="paneerpizza") {
price = 260;

}
else if(foodName=="cornpizza") {
price = 230;

}
else if(foodName=="onionpizza") {
price = 210;

}
else if(foodName=="capsicumpizza") {
price = 220;

}
else if(foodName=="tomatopizza") {
price = 210;

}
else if(foodName=="mushroompizza") {
price = 250;

}
else if(foodName=="extracheesepizza") {
price = 300;

}
else if(foodName=="cheeseburstpizza") {
price = 320;

}
else if(foodName=="italianpizza") {
price = 290;

}
else if(foodName=="mexicanpizza") {
price = 300;

}
else if(foodName=="spicypizza") {
price = 270;

}
else if(foodName=="bbqpizza") {
price = 310;

}
else if(foodName=="chickenpizza") {
price = 330;

}
else if(foodName=="tandoorichickenpizza") {
price = 350;

}
else if(foodName=="pepperonipizza") {
price = 360;

}
else if(foodName=="sausagepizza") {
price = 370;

}
else if(foodName=="garlicbread") {
price = 120;

}
else if(foodName=="stuffedgarlicbread") {
price = 150;

}
else if(foodName=="cheesegarlicbread") {
price = 160;

}
else if(foodName=="pizzabread") {
price = 170;

}
else if(foodName=="vegwrap") {
price = 140;

}
else if(foodName=="paneerwrap") {
price = 160;

}
else if(foodName=="chickenwrap") {
price = 180;

}
else if(foodName=="pastared") {
price = 190;

}
else if(foodName=="pastawhite") {
price = 200;

}
else if(foodName=="cheesepasta") {
price = 210;

}
else if(foodName=="vegsandwich") {
price = 120;

}
else if(foodName=="cheesesandwich") {
price = 150;

}
else if(foodName=="chickensandwich") {
price = 180;

}
else if(foodName=="frenchfries") {
price = 100;

}
else if(foodName=="cheesefries") {
price = 130;

}
else if(foodName=="perifries") {
price = 140;

}
else if(foodName=="potatowedges") {
price = 120;

}
else if(foodName=="chickenwings") {
price = 220;

}
else if(foodName=="hotwings") {
price = 240;

}
else if(foodName=="bbqwings") {
price = 250;

}
else if(foodName=="chickenlollipop") {
price = 230;

}
else if(foodName=="chickennuggets") {
price = 210;

}
else if(foodName=="vegroll") {
price = 130;

}
else if(foodName=="paneerroll") {
price = 150;

}
else if(foodName=="chickenroll") {
price = 170;

}
else if(foodName=="brownie") {
price = 90;

}
else if(foodName=="chocobrownie") {
price = 110;

}
else if(foodName=="lava cake") {
price = 120;

}
else if(foodName=="icecreamcup") {
price = 80;

}
else if(foodName=="chocoshake") {
price = 140;

}
else if(foodName=="coldcoffee") {
price = 130;

}
else if(foodName=="softdrink") {
price = 60;

}
else if(foodName=="waterbottle") {
price=20;
}
else {
System.out.println("Food not found");
}
return price;
}
public static double getprice(String foodName,int quantity)
{
double price = 0.0;

if(foodName=="cheesepizza")
{
price = 250 * quantity;
}
else if(foodName=="margheritapizza")
{
price = 220 * quantity;
}
else if(foodName=="farmhousepizza")
{
price = 280 * quantity;
}
else if(foodName=="vegpizza")
{
price = 240 * quantity;
}
else if(foodName=="paneerpizza")
{
price = 260 * quantity;
}
else if(foodName=="cornpizza")
{
price = 230 * quantity;
}
else if(foodName=="onionpizza")
{
price = 210 * quantity;
}
else if(foodName=="capsicumpizza")
{
price = 220 * quantity;
}
else if(foodName=="tomatopizza")
{
price = 210 * quantity;
}
else if(foodName=="mushroompizza")
{
price = 250 * quantity;
}
else if(foodName=="extracheesepizza")
{
price = 300 * quantity;
}
else if(foodName=="cheeseburstpizza")
{
price = 320 * quantity;
}
else if(foodName=="italianpizza")
{
price = 290 * quantity;
}
else if(foodName=="mexicanpizza")
{
price = 300 * quantity;
}
else if(foodName=="spicypizza")
{
price = 270 * quantity;
}
else if(foodName=="bbqpizza")
{
price = 310 * quantity;
}
else if(foodName=="chickenpizza")
{
price = 330 * quantity;
}
else if(foodName=="tandoorichickenpizza")
{
price = 350 * quantity;
}
else if(foodName=="pepperonipizza")
{
price = 360 * quantity;
}
else if(foodName=="sausagepizza")
{
price = 370 * quantity;
}
else if(foodName=="garlicbread")
{
price = 120 * quantity;
}
else if(foodName=="stuffedgarlicbread")
{
price = 150 * quantity;
}
else if(foodName=="cheesegarlicbread")
{
price = 160 * quantity;
}
else if(foodName=="pizzabread")
{
price = 170 * quantity;
}
else if(foodName=="vegwrap")
{
price = 140 * quantity;
}
else if(foodName=="paneerwrap")
{
price = 160 * quantity;
}
else if(foodName=="chickenwrap")
{
price = 180 * quantity;
}
else if(foodName=="pastared")
{
price = 190 * quantity;
}
else if(foodName=="pastawhite")
{
price = 200 * quantity;
}
else if(foodName=="cheesepasta")
{
price = 210 * quantity;
}
else if(foodName=="vegsandwich")
{
price = 120 * quantity;
}
else if(foodName=="cheesesandwich")
{
price = 150 * quantity;
}
else if(foodName=="chickensandwich")
{
price = 180 * quantity;
}
else if(foodName=="frenchfries")
{
price = 100 * quantity;
}
else if(foodName=="cheesefries")
{
price = 130 * quantity;
}
else if(foodName=="perifries")
{
price = 140 * quantity;
}
else if(foodName=="potatowedges")
{
price = 120 * quantity;
}
else if(foodName=="chickenwings")
{
price = 220 * quantity;
}
else if(foodName=="hotwings")
{
price = 240 * quantity;
}
else if(foodName=="bbqwings")
{
price = 250 * quantity;
}
else if(foodName=="chickenlollipop")
{
price = 230 * quantity;
}
else if(foodName=="chickennuggets")
{
price = 210 * quantity;
}
else if(foodName=="vegroll")
{
price = 130 * quantity;
}
else if(foodName=="paneerroll")
{
price = 150 * quantity;
}
else if(foodName=="chickenroll")
{
price = 170 * quantity;
}
else if(foodName=="brownie")
{
price = 90 * quantity;
}
else if(foodName=="chocobrownie")
{
price = 110 * quantity;
}
else if(foodName=="lava cake")
{
price = 120 * quantity;
}
else if(foodName=="icecreamcup")
{
price = 80 * quantity;
}
else if(foodName=="chocoshake")
{
price = 140 * quantity;
}
else if(foodName=="coldcoffee")
{
price = 130 * quantity;
}
else if(foodName=="softdrink")
{
price = 60 * quantity;
}
else if(foodName=="waterbottle")
{
price = 20 * quantity;
}

return price;
}
}

