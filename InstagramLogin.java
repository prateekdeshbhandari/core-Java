class InstagramLogin {
    public static void main(String[] a) {
	instagramLoginPage("India","user@instagram.com","Email","insta_user","insta@123",1200,9876543210L);
	}
static void instagramLoginPage(String appLocation,String emailId ,String loginType,String userName,String password,int followers,long userId){
	System.out.println("appLocation: " + appLocation +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nfollowers: " + followers +
	"\nuserId: " + userId);
    }
}
