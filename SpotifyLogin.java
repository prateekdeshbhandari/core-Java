class SpotifyLogin {
    public static void main(String[] a) {
	spotifyLoginPage("Spotify","user@spotify.com","Free","music_user","sp@123",12,70707070L);
	}
	static void spotifyLoginPage(String app,String emailId ,String plan,String userName,String password,int playlists ,long spotifyId){
	System.out.println("app: " + app +
	"\nemailId: " + emailId +
	"\nplan: " + plan +
	"\nuserName: " + userName +
	"\npassword: " + password +
	"\nplaylists: " + playlists +
	"\nspotifyId: " + spotifyId );
    }
}
