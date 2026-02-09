class GmailLogin {
    public static void main(String[] a) {
	gmailLoginPage("Google","user@gmail.com", "OTP", "gmail_user","gm@123", 250,111222333L);
	}
	static void gmailLoginPage(String server,String emailId,String loginType ,String userName ,String password ,int inboxCount){
	System.out.println("server: " + server +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\ninboxCount: " + inboxCount +
	"\naccountId: " + accountId);
    }
}
