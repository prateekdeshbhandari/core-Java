class SwiggyLogin {
    public static void main(String[] a) {
	swigyLoginPage("Swiggy","9123456789","OTP", "food_user", "sw@123",45,60606060L);
	}
	static void swigyLoginPage(String app ,String mobile ,String loginType ,String userName,String password,String password,int orders ,long userId){
	System.out.println("app: " + app +
	"\nmobile: " + mobile +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\norders: " + orders +
	"\nuserId: " + userId);
    }
}
