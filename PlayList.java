class PlayList {

    String songNames[] = new String[15];
    int index;

    public boolean getSong(String song) {
        boolean isAdded = false;

        if (song != null && !song.isEmpty()) {
            songNames[index] = song;
            index++;
            isAdded = true;
        } else {
            System.out.println(song + " invalid");
        }

        return isAdded;
    }

    public void printSongs() {
        for (String s : songNames) {
            System.out.println("Song name is: " + s);
        }
    }
}

