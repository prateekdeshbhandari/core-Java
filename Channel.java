class Channel {
	int channelId;
	String channelName;
	String genre;
	String language;
	boolean isHD;
	public void getChannelDetails() {
		System.out.println("ChannelId: " + channelId);
		System.out.println("ChannelName: " + channelName);
		System.out.println("Genre: " + genre);
		System.out.println("Language: " + language);
		System.out.println("IsHD: " + isHD);
	}
}