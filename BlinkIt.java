class BlinkIt {

public static double getprice(String foodName) {
double price = 0.0;

if(foodName=="energybar") {
price = 40.0;
}
else if(foodName=="proteinbar") {
price = 60.00;
}
else if(foodName=="greentea") {
price = 120.99;
}
else if(foodName=="blackcoffee") {
price = 150;
}
else if(foodName=="instantcoffee") {
price = 140;
}
else if(foodName=="coldcoffee") {
price = 90;
}
else if(foodName=="milkshake") {
price = 80;
}
else if(foodName=="smoothie") {
price = 110;
}
else if(foodName=="proteinshake") {
price = 200;
}
else if(foodName=="softdrinkcan") {
price = 40;
}
else if(foodName=="energydrink") {
price = 120;
}
else if(foodName=="coconutwater") {
price = 60;
}
else if(foodName=="lemonjuice") {
price = 50;
}
else if(foodName=="sugarfree") {
price = 90;
}
else if(foodName=="dryfruitsbox") {
price = 300;
}
else if(foodName=="almonds") {
price = 250;
}
else if(foodName=="cashews") {
price = 260;
}
else if(foodName=="pistachio") {
price = 280;
}
else if(foodName=="raisins") {
price = 120;
}
else if(foodName=="datespack") {
price = 150;
}
else if(foodName=="nachoschips") {
price = 90;
}
else if(foodName=="tortillachips") {
price = 100;
}
else if(foodName=="popcornbucket") {
price = 120;
}
else if(foodName=="cheeseballs") {
price = 80;
}
else if(foodName=="kurkure") {
price = 20;
}
else if(foodName=="namkeenmix") {
price = 60;
}
else if(foodName=="bhujia") {
price = 70;
}
else if(foodName=="mathri") {
price = 80;
}
else if(foodName=="rusk") {
price = 60;
}
else if(foodName=="cornflakesbar") {
price = 40;
}
else if(foodName=="chocobar") {
price = 50;
}
else if(foodName=="candypack") {
price = 30;
}
else if(foodName=="lollipop") {
price = 20;
}
else if(foodName=="jelly") {
price = 45;
}
else if(foodName=="marshmallow") {
price = 70;
}
else if(foodName=="icecandy") {
price = 25;
}
else if(foodName=="frozenpizza") {
price = 180;
}
else if(foodName=="frozennuggets") {
price = 200;
}
else if(foodName=="frozenfries") {
price = 150;
}
else if(foodName=="frozenparatha") {
price = 120;
}
else if(foodName=="readymeal") {
price = 160;
}
else if(foodName=="cupnoodles") {
price = 50;
}
else if(foodName=="souppacket") {
price = 40;
}
else if(foodName=="ketchuppack") {
price = 90;
}
else if(foodName=="mayonnaise") {
price = 120;
}
else if(foodName=="pastasauce") {
price = 130;
}
else if(foodName=="oliveoil") {
price = 350;
}
else if(foodName=="butterscotchicecream") {
price = 160;
}
else if(foodName=="chocolateicecream") {
price = 170;
}
else if(foodName=="vanillaicecream") {
price = 150;
}
else if(foodName=="strawberryicecream") {
price = 160;
}
else if(foodName=="familyjuicepack") {
price = 180;
}
else if(foodName=="mineralwatercan") {
price = 90;
}
else {
System.out.println("Food not found");
}
return price;
}
public static double getprice(String foodName,int quantity)
{
double price = 0.0;

if(foodName=="energybar")
{
price = 40.0 * quantity;
}
else if(foodName=="proteinbar")
{
price = 60.0 * quantity;
}
else if(foodName=="greentea")
{
price = 120.99 * quantity;
}
else if(foodName=="blackcoffee")
{
price = 150 * quantity;
}
else if(foodName=="instantcoffee")
{
price = 140 * quantity;
}
else if(foodName=="coldcoffee")
{
price = 90 * quantity;
}
else if(foodName=="milkshake")
{
price = 80 * quantity;
}
else if(foodName=="smoothie")
{
price = 110 * quantity;
}
else if(foodName=="proteinshake")
{
price = 200 * quantity;
}
else if(foodName=="softdrinkcan")
{
price = 40 * quantity;
}
else if(foodName=="energydrink")
{
price = 120 * quantity;
}
else if(foodName=="coconutwater")
{
price = 60 * quantity;
}
else if(foodName=="lemonjuice")
{
price = 50 * quantity;
}
else if(foodName=="sugarfree")
{
price = 90 * quantity;
}
else if(foodName=="dryfruitsbox")
{
price = 300 * quantity;
}
else if(foodName=="almonds")
{
price = 250 * quantity;
}
else if(foodName=="cashews")
{
price = 260 * quantity;
}
else if(foodName=="pistachio")
{
price = 280 * quantity;
}
else if(foodName=="raisins")
{
price = 120 * quantity;
}
else if(foodName=="datespack")
{
price = 150 * quantity;
}
else if(foodName=="nachoschips")
{
price = 90 * quantity;
}
else if(foodName=="tortillachips")
{
price = 100 * quantity;
}
else if(foodName=="popcornbucket")
{
price = 120 * quantity;
}
else if(foodName=="cheeseballs")
{
price = 80 * quantity;
}
else if(foodName=="kurkure")
{
price = 20 * quantity;
}
else if(foodName=="namkeenmix")
{
price = 60 * quantity;
}
else if(foodName=="bhujia")
{
price = 70 * quantity;
}
else if(foodName=="mathri")
{
price = 80 * quantity;
}
else if(foodName=="rusk")
{
price = 60 * quantity;
}
else if(foodName=="cornflakesbar")
{
price = 40 * quantity;
}
else if(foodName=="chocobar")
{
price = 50 * quantity;
}
else if(foodName=="candypack")
{
price = 30 * quantity;
}
else if(foodName=="lollipop")
{
price = 20 * quantity;
}
else if(foodName=="jelly")
{
price = 45 * quantity;
}
else if(foodName=="marshmallow")
{
price = 70 * quantity;
}
else if(foodName=="icecandy")
{
price = 25 * quantity;
}
else if(foodName=="frozenpizza")
{
price = 180 * quantity;
}
else if(foodName=="frozennuggets")
{
price = 200 * quantity;
}
else if(foodName=="frozenfries")
{
price = 150 * quantity;
}
else if(foodName=="frozenparatha")
{
price = 120 * quantity;
}
else if(foodName=="readymeal")
{
price = 160 * quantity;
}
else if(foodName=="cupnoodles")
{
price = 50 * quantity;
}
else if(foodName=="souppacket")
{
price = 40 * quantity;
}
else if(foodName=="ketchuppack")
{
price = 90 * quantity;
}
else if(foodName=="mayonnaise")
{
price = 120 * quantity;
}
else if(foodName=="pastasauce")
{
price = 130 * quantity;
}
else if(foodName=="oliveoil")
{
price = 350 * quantity;
}
else if(foodName=="butterscotchicecream")
{
price = 160 * quantity;
}
else if(foodName=="chocolateicecream")
{
price = 170 * quantity;
}
else if(foodName=="vanillaicecream")
{
price = 150 * quantity;
}
else if(foodName=="strawberryicecream")
{
price = 160 * quantity;
}
else if(foodName=="familyjuicepack")
{
price = 180 * quantity;
}
else if(foodName=="mineralwatercan")
{
price = 90 * quantity;
}

return price;
}
}

