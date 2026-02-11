class Computer {
    static boolean power;

    static boolean button(){
        if(power==false){
            power=true;
            System.out.println("Computer ON");
        }
		else if(power==true){
            power=false;
            System.out.println("Computer OFF");
        }
        return power;
    }
}


