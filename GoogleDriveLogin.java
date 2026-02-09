class GoogleDriveLogin {
    public static void main(String[] a) {
	googleDrivLoginPage( "Google Drive","user@gmail.com","Google","drive_user","gd@123",12.5, 90909090L);
	}
	static void googleDrivLoginPage(String service,String emailId,String loginType ,String userName,String password,double storageUsed,long driveId ){
	System.out.println("service: " + service +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nstorageUsed: " + storageUsed +
	"\ndriveId: " + driveId);
    }
}
