class Cricket{

String team;
String player;
int runs;
int balls;
int fours;
int sixes;
int wickets;
int overs;
int extras;
int total;
String venue;
String captain;
boolean win;
int catches;
int runouts;
int stumpings;
int wides;
int noballs;
int strikeRate;
int economy;

Cricket(String team,String player,int runs,int balls,int fours,int sixes,int wickets,int overs,int extras,int total,String venue,String captain,boolean win,int catches,int runouts,int stumpings,int wides,int noballs,int strikeRate,int economy){

this.team=team;
this.player=player;
this.runs=runs;
this.balls=balls;
this.fours=fours;
this.sixes=sixes;
this.wickets=wickets;
this.overs=overs;
this.extras=extras;
this.total=total;
this.venue=venue;
this.captain=captain;
this.win=win;
this.catches=catches;
this.runouts=runouts;
this.stumpings=stumpings;
this.wides=wides;
this.noballs=noballs;
this.strikeRate=strikeRate;
this.economy=economy;

System.out.println("Team:"+team+" Player:"+player+" Runs:"+runs+" Balls:"+balls+
" Fours:"+fours+" Sixes:"+sixes+" Wickets:"+wickets+" Overs:"+overs+
" Extras:"+extras+" Total:"+total+" Venue:"+venue+" Captain:"+captain+
" Win:"+win+" Catches:"+catches+" Runouts:"+runouts+" Stumpings:"+stumpings+
" Wides:"+wides+" Noballs:"+noballs+" StrikeRate:"+strikeRate+" Economy:"+economy);

}
}