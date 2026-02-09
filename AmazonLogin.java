class AmazonLogin {
    public static void main(String[] a) {
	amazonLoginPage("Amazon", "user@amazon.com","Email","amazon_user","amz@123", 25, 10101010);
	}
	
	static void amazonLoginPage(String site,String emailId,String loginType,String userName,String password,int orders,long customerId){
	System.out.println("site: " + site +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\norders: " + orders +
	"\ncustomerId: " + customerId);
	}
}
