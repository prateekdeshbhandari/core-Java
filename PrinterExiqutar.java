class PrinterExiqutar{
public static void main(String [] p){
boolean refon=Printer.onoroff();
System.out.println("Printer canected: "+refon);
boolean refoff=Printer.onoroff();
System.out.println("Printer discanecteds: "+refoff);
}
}