class ComputerExecutor{
    public static void main(String[] args){
        boolean a=Computer.button();
        System.out.println("Connected: "+a);
        boolean b=Computer.button();
        System.out.println("Disconnected: "+b);
    }
}