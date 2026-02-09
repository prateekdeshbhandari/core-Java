class PaytmLogin {
    public static void main(String[] a) {
paytmLoginPage("Paytm","9876543210","OTP","paytm_user","pt@123", 1500.75,30303030L);
	}
	static void paytmLoginPage(String app ,String mobile,String loginType ,String userName,String password,double walletBalance,long accountId){
	System.out.println("app: " + app +
	"\nmobile: " + mobile +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nwalletBalance: " + walletBalance +
	"\naccountId: " + accountId);
    }
}
