class Jacket{
    String brand;
    String color;
    String size;
    double price;
    boolean zipper;

    Jacket(String brand,String color,String size,double price,boolean zipper){
        this.brand=brand;
        this.color=color;
        this.size=size;
        this.price=price;
        this.zipper=zipper;
        System.out.println("Jacket :"+brand+" "+color+" "+size+" "+price+" "+zipper);
    }
}