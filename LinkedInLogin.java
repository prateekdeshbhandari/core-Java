class LinkedInLogin {
    public static void main(String[] a) {
	linkedinLoginPage( "LinkedIn","user@linkedin.com","Email", "linkedin_user","ln@123",350,444555666L);
	}
static void linkedinLoginPage(String company,String emailId,String loginType,String password,int connections ,long profileId ){
	System.out.println("company: " + company +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nconnections: " + connections +
	"\nprofileId: " + profileId);
    }
}
