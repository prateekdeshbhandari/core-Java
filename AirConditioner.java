class AirConditioner {
    static boolean isOn;

    static boolean press(){
        if(isOn==false){
            isOn=true;
            System.out.println("ac is ON");
        }else(ison==true){
            isOn=false;
            System.out.println("ac is OFF");
        }
        return isOn;
    }
}


