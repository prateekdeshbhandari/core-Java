class Television {

    String channelNames[] = new String[17];
    int index;

    public boolean getChannel(String channel) {
        boolean isAdded = false;

        if (channel != null && !channel.isEmpty()) {
            channelNames[index] = channel;
            index++;
            isAdded = true;
        } else {
            System.out.println(channel + " invalid");
        }

        return isAdded;
    }

    public void printChannels() {
        for (String ch : channelNames) {
            System.out.println("Channel name is: " + ch);
        }
    }
}

