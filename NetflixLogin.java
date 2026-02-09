class NetflixLogin {
    public static void main(String[] a) {
	netflixLoginPage( "Netflix","user@netflix.com","Premium","User1", "nf@123",120, 80808080L);
	}
static void netflixLoginPage(String app,String emailId,String plan,String profileName,String password,int watchHours,long profileId ){
	System.out.println("app: " + app +
	"\nemailId: " + emailId +
	"\nplan: " + plan +
	"\nprofileName: " + profileName +
	"\npassword: " + password +
	"\nwatchHours: " + watchHours +
	"\nprofileId: " + profileId);
    }
}
