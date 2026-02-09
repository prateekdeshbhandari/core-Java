class TwitterLogin {
    public static void main(String[] a) {
	twitterLoginPage( "Twitter","user@twitter.com","Username",, "tweet_user","tw@123", 900, 999888777L);
	}
	static void twitterLoginPage(String platform,String emailId,String loginWay,String userName ,String password,int tweets,long twitterId){
	System.out.println("platform: " + platform +
	"\nemailId: " + emailId +
	"\nloginWay: " + loginWay +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\ntweets: " + tweets +
	"\ntwitterId: " + twitterId);
    }
}
