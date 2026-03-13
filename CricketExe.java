class CricketExe{
public static void main(String[] cricket){

Cricket c1=new Cricket("India","Virat",80,60,8,2,0,0,5,200,"Bangalore","Rohit",true,2,0,0,1,0,133,6);
c1.team="Australia"; c1.player="Smith"; c1.runs=70;
System.out.println("Cricket :"+c1.team+" "+c1.player+" "+c1.runs);

Cricket c2=new Cricket("India","Rohit",90,65,10,3,0,0,6,210,"Mumbai","Rohit",true,1,0,0,2,0,140,5);
c2.team="England"; c2.player="Root"; c2.runs=60;
System.out.println("Cricket :"+c2.team+" "+c2.player+" "+c2.runs);

Cricket c3=new Cricket("India","Gill",70,55,7,1,0,0,4,195,"Delhi","Rohit",true,0,0,0,1,0,128,6);
c3.team="Pakistan"; c3.player="Babar"; c3.runs=85;
System.out.println("Cricket :"+c3.team+" "+c3.player+" "+c3.runs);

Cricket c4=new Cricket("India","Rahul",75,58,6,2,0,0,3,190,"Chennai","Rohit",true,1,0,0,0,0,129,7);
c4.team="SouthAfrica"; c4.player="Markram"; c4.runs=72;
System.out.println("Cricket :"+c4.team+" "+c4.player+" "+c4.runs);

Cricket c5=new Cricket("India","Hardik",60,40,5,3,1,0,2,180,"Kolkata","Rohit",true,1,0,0,0,0,150,8);
c5.team="NewZealand"; c5.player="Williamson"; c5.runs=74;
System.out.println("Cricket :"+c5.team+" "+c5.player+" "+c5.runs);

}
}