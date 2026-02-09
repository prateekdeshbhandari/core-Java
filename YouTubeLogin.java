class YouTubeLogin {
    public static void main(String[] a) {
	youtubeLoginPage("YouTube","user@gmail.com","Google","TechChannel", "yt@123",10000,555444333L);
	}
	static void youtubeLoginPage(String platform,String emailId ,String loginType,String channelName ,String password,int subscribers ,long channelId ){
	System.out.println("platform: " + platform +
	"\nemailId: " + emailId +
	"\nloginType: " + loginType +
	"\nchannelName: " + channelName +
	"\npassword: " + password +
	"\nsubscribers: " + subscribers +
	"\nchannelId: " + channelId);
    }
}
