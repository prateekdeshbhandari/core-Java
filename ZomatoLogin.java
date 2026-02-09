class ZomatoLogin {
    public static void main(String[] a) {
zomantoLoginPage("Zomato","user@zomato.com","Email","zom_user", "zo@123",18,50505050L);
	}
	static void zomantoLoginPage(String app ,String emailId,String loginType,String userName ,String password ,int reviews ,long userId){
	System.out.println(
	"app: " + app +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nreviews: " + reviews +
	"\nuserId: " + userId);
    }
}
