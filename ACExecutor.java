class ACExecutor{
    public static void main(String[] args){
        boolean x=AirConditioner.press();
        System.out.println("ac connected: "+x);
        boolean y=AirConditioner.press();
        System.out.println("ac disconnected: "+y);
    }
}