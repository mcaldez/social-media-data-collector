package com.mcaldez.datacollector.dto;

import java.util.List;

public class YoutubeChannelResponse {
    private List<ChannelItem> items;

    public List<ChannelItem> getItems() {
        return items;
    }

    public void setItems(List<ChannelItem> items) {
        this.items = items;
    }
}
