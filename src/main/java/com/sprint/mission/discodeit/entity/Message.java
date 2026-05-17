package com.sprint.mission.discodeit.entity;

import java.util.UUID;

public class Message extends BaseEntity {
    private String content;
    private UUID channelId;

    public Message(String content){
        super();
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void update(String content) {
        this.content = content;
        touch();
    }

}
