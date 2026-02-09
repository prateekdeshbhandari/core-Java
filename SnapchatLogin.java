class SnapchatLogin {
    public static void main(String[] a) {
	snapchartLoginPage("Snapchat","user@snap.com","Mobile","snap_user","snap@123", 120, 777666555L);
	}
	static void snapchartLoginPage(String appName ,String emailId,String loginMethod,String userName,	String password,	int snaps,long snapId ){
	System.out.println("appName: " + appName +
	"\nemailId: " + emailId +
	"\nloginMethod: " + loginMethod +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nsnaps: " + snaps +
	"\nsnapId: " + snapId);
    }
}
