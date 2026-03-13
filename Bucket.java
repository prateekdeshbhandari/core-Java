class Bucket{
    String brand;
    String color;
    int capacity;
    double price;
    boolean lid;

    Bucket(String brand,String color,int capacity,double price,boolean lid){
        this.brand=brand;
        this.color=color;
        this.capacity=capacity;
        this.price=price;
        this.lid=lid;
        System.out.println("Bucket :"+brand+" "+color+" "+capacity+" "+price+" "+lid);
    }
}