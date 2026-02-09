class FacebookLogin {
    public static void main(String[] a) {
	facebookLoginPage( "India","user@facebook.com","Email","fb_user","fb#123",500,123456789L);
	}
	static void facebookLoginPage(String country ,String emailId,String loginMethod,String userName,String password,int friends,long profileId){
	System.out.println("country: " + country +
	"\nemailId: " + emailId +
	"\nloginMethod: " + loginMethod +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nfriends: " + friends +
	"\nprofileId: " + profileId);
    }
}
