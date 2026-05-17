package com.sprint.mission.discodeit.entity;

import java.util.UUID;

public class Channel extends BaseEntity {

    private String name;
    private UUID channelId;

    public Channel(String name) {
        super();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void update(String name) {
        this.name = name;
        touch();
    }
}
